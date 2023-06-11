package powerManager.Controller.LoadBalancer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import powerManager.Controller.IoBroker.Service.IoBrokerConsumerService;
import powerManager.Controller.IoBroker.Service.IoBrokerProducerService;
import powerManager.Controller.StateMachine.Model.SM_Consumer;
import powerManager.Controller.StateMachine.Model.SM_Producer;
import powerManager.Controller.StateMachine.Model.SortPriority;

import java.util.List;

import static powerManager.Constants.Constants.switchingThreshold;

/**
 *<h1>Loadbalancer</h1>
 * Balances the available power
 * <br>
 * <br>
 * <b>NOTE: Decisions made by</b>
 * <pre>
 *  - Priority
 *  - Minimum runtime
 *
 *  </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   11.06.2023
 */
@Controller
public class LoadBalancer {

    private final IoBrokerConsumerService ioBrokerConsumerService;
    private final IoBrokerProducerService ioBrokerProducerService;

    @Autowired
    public LoadBalancer(IoBrokerConsumerService ioBrokerConsumerService,
                        IoBrokerProducerService ioBrokerProducerService){
        this.ioBrokerConsumerService = ioBrokerConsumerService;
        this.ioBrokerProducerService = ioBrokerProducerService;
    }

    /**
     * Calculate the total available power of all producer devices
     * @param producerList List of all producers
     * @return Total power of all producers
     */
    private Integer calculateTotalAvailablePower(List<SM_Producer> producerList){
        Integer power = 0;
        for(SM_Producer producer : producerList){
            if(producer.getActualPower() != null) {
                power += producer.getActualPower();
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
        Integer expectedConsumption = 0;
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
     * Check the actual consumption of every device to determine if the device is "on" of "off"
     * @param consumerList List of all consumers
     */
    public void setActualStatus(List<SM_Consumer> consumerList){
        for (SM_Consumer smConsumer : consumerList) {
            if(smConsumer.getActualConsumption() != null && smConsumer.getActualConsumption()> switchingThreshold ) {
                smConsumer.setStatus("On");
            } else {
                smConsumer.setStatus("Off");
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
     * @param producerList List of all producers
     * @param consumerList List of all consumers
     */
    public void powerBalancing(List<SM_Producer> producerList, List<SM_Consumer> consumerList ){
        Integer totalPower = calculateTotalAvailablePower(producerList);
        Integer expectedConsumption = calculateTotalExpectedConsumption(consumerList);
        Integer remainingPower = totalPower;

        System.out.println("Total power available: " + totalPower +"\n" + "Total expected consumption: " +expectedConsumption );
        consumerList.sort(new SortPriority());
        for(SM_Consumer consumer : consumerList){
            if(consumer.getStatus().equals("On")){
                remainingPower -= consumer.getActualConsumption();
            }
        }
        System.out.println("Remaining Power : " + remainingPower);

            }
}
