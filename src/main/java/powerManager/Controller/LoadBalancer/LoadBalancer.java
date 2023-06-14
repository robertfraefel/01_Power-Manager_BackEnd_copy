package powerManager.Controller.LoadBalancer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import powerManager.Controller.IoBroker.Service.IoBrokerConsumerService;
import powerManager.Controller.IoBroker.Service.IoBrokerHouseConsumptionService;
import powerManager.Controller.IoBroker.Service.IoBrokerProducerService;
import powerManager.Controller.StateMachine.Model.*;

import java.time.Instant;
import java.util.List;

import static powerManager.Constants.Constants.*;

/**
 *<h1>Loadbalancer</h1>
 * Balances the available power
 * <br>
 * <br>
 * <b>NOTE: Decisions made by</b>
 * <pre>
 *  - Priority
 *  - Minimum runtime
 *  - ON and OFF state
 *
 *  </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   14.06.2023
 */
@Controller
public class LoadBalancer {

    private final IoBrokerConsumerService ioBrokerConsumerService;
    private final IoBrokerProducerService ioBrokerProducerService;
    private final IoBrokerHouseConsumptionService ioBrokerHouseConsumptionService;

    Integer power;
    Integer expectedConsumption;
    Integer remainingPower;


    @Autowired
    public LoadBalancer(IoBrokerConsumerService ioBrokerConsumerService,
                        IoBrokerProducerService ioBrokerProducerService,
                        IoBrokerHouseConsumptionService ioBrokerHouseConsumptionService){
        this.ioBrokerConsumerService = ioBrokerConsumerService;
        this.ioBrokerProducerService = ioBrokerProducerService;
        this.ioBrokerHouseConsumptionService = ioBrokerHouseConsumptionService;
    }

    /**
     * Calculate the total available power of all producer devices and subtract the actual consumption of the house
     * @param producerList List of all producers
     * @param houseConsumptionList List of house consumption devices
     * @return Total available power
     */
    private Integer calculateTotalAvailablePower(List<SM_Producer> producerList, List<SM_HouseConsumption> houseConsumptionList){
        power = 0;
        for(SM_Producer producer : producerList){
            if(producer.getActualPower() != null) {
                power += producer.getActualPower();
            }
        }
        for(SM_HouseConsumption houseConsumption : houseConsumptionList){
            if(houseConsumption.getTotalConsumption() != null) {
                power -= houseConsumption.getTotalConsumption();
            }
        }
        return power;
    }

    /**
     * Calculate the total expected consumption of all consumer devices
     * @param ConsumerList List of all consumers
     * @return Total expected consumption of all consumer devices
     */
    private Integer calculateTotalExpectedConsumption(List<SM_Consumer> ConsumerList){
        expectedConsumption = 0;
        for(SM_Consumer consumer : ConsumerList){
            expectedConsumption += consumer.getExpectedConsumption();
        }
        return expectedConsumption;
    }

    /**
     * Get the actual consumption of every consumer in the consumerList
     * @param consumerList List of all consumers
     */
    public void getActualConsumption(List<SM_Consumer> consumerList){
        for (SM_Consumer smConsumer : consumerList) {
            smConsumer
                    .setActualConsumption(
                            ioBrokerConsumerService
                                    .getActualConsumption(
                                            smConsumer
                                                    .getURL_actualConsumption()));

        }
    }
    /**
     * Get the actual consumption of every consumer in the consumerList
     * @param houseConsumptionList List of all consumers
     */
    public void getTotalHouseConsumption(List<SM_HouseConsumption> houseConsumptionList){
        for (SM_HouseConsumption smHouseConsumption : houseConsumptionList) {
            smHouseConsumption
                    .setTotalConsumption(
                            ioBrokerHouseConsumptionService
                                    .getHouseConsumption(
                                            smHouseConsumption
                                                    .getURL_totalConsumption()));

        }
    }
    /**
     * Check the actual consumption of every device to determine if the device is "on" of "off"
     * @param consumerList List of all consumers
     */
    public void setActualStatus(List<SM_Consumer> consumerList){
        for (SM_Consumer smConsumer : consumerList) {
            if(smConsumer.getActualConsumption() != null && smConsumer.getActualConsumption()> switchingThreshold ) {
                smConsumer.setStatus(powerOnStatus);
            } else {
                smConsumer.setStatus(powerOffStatus);
            }
        }
    }

    /**
     * Get the actual power of every producer in the producerList
     * @param producerList List of all producers
     */
    public void getActualPower(List<SM_Producer> producerList){
        for (SM_Producer smProducer : producerList) {
            smProducer
                    .setActualPower(
                            ioBrokerProducerService
                                    .getActualPower(
                                            smProducer
                                                    .getURL_actualPower()));

        }
    }

    /**
     * Balances the available power
     * <p>
     * Steps:
     *       <li>Calculate the total available power</li>
     *       <li>Sort all consumer by its priority</li>
     *       <li>for each consumer which is turned off, and the available power is bigger than the expected consumption of the consumer device
     *          --> turn on device</li>
     *       <li>Sort all consumer by its priority inverse</li>
     *       <li>for each consumer which is turned on, and the available power is lower than 0 --> turn on device</li>
     *
     * @param producerList List of all producers
     * @param consumerList List of all consumers
     */
    public void powerBalancing(List<SM_Producer> producerList, List<SM_Consumer> consumerList, List<SM_HouseConsumption> houseConsumptionList){
        Integer totalPower = calculateTotalAvailablePower(producerList, houseConsumptionList );
        Integer expectedConsumption = calculateTotalExpectedConsumption(consumerList);
        remainingPower = totalPower;

        System.out.println("Total power available: " + totalPower +"\n" + "Total expected consumption: " +expectedConsumption );
        consumerList.sort(new SortPriority());
        for(SM_Consumer consumer : consumerList) {
            if((remainingPower > consumer.getExpectedConsumption()) && consumer.getStatus().equals(powerOffStatus)){
                ioBrokerConsumerService.setPowerCommand(consumer.getURL_powerOnCmd());
                remainingPower -= consumer.getExpectedConsumption();
                consumer.setSwitchOnTime(Instant.now().toEpochMilli());
            }
        }
        consumerList.sort(new SortPriorityInverse());
        for(SM_Consumer consumer : consumerList) {
            if((remainingPower < 0) && consumer.getStatus().equals(powerOnStatus)){
                if(consumer.getSwitchOnTime() < (Instant.now().toEpochMilli() + consumer.getMinRunTime())) {
                ioBrokerConsumerService.setPowerCommand(consumer.getURL_powerOffCmd());
                }
            }
        }
    }
}
