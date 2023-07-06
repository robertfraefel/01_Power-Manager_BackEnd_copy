package powerManager.Controller.LoadBalancer;

import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import powerManager.Controller.IoBroker.IoBrokerConsumerService;
import powerManager.Controller.IoBroker.IoBrokerHouseConsumptionService;
import powerManager.Controller.IoBroker.IoBrokerProducerService;
import powerManager.Controller.StateMachine.Model.*;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.List;

import static powerManager.Constants.Constants.*;
/**
 *<h1>Loadbalancer</h1>
 * Balances the available power
 * <br>
 * <br>
 * <b>NOTE: Decisions made by</b>
 * <pre>
 *  - Available power
 *  - Expected consumption
 *  - Priority
 *  - Minimum runtime
 *  - ON and OFF state
 *  - mode
 *
 *  </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   14.06.2023
 */
@Controller
@Getter
public class LoadBalancer {

    private final IoBrokerConsumerService ioBrokerConsumerService;
    private final IoBrokerProducerService ioBrokerProducerService;
    private final IoBrokerHouseConsumptionService ioBrokerHouseConsumptionService;
    private final Average powerAverage = new Average();
    private final Average consumptionAverage = new Average();

    Integer power;
    Integer consumption;
    Integer expectedConsumption;
    Integer remainingPower;
    String lastPowerONCommandLog;
    String lastPowerOFFCommandLog;
    SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

    private final Logger logger = LoggerFactory.getLogger(LoadBalancer.class);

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
    public Integer calculateTotalAvailablePower(List<SM_Producer> producerList, List<SM_HouseConsumption> houseConsumptionList){
        power =0;
        consumption = 0;
        for(SM_Producer producer : producerList){
            if(producer.getActualPower() != null) {
                power += producer.getActualPower();
            }
        }
        logger.info("Power from producer: " + power);
        powerAverage.addValue(power);
        power = powerAverage.getAverage();
        logger.info("Average power: " + power);

        for(SM_HouseConsumption houseConsumption : houseConsumptionList){
            if(houseConsumption.getTotalConsumption() != null) {
                consumption += houseConsumption.getTotalConsumption();
            }
        }
        logger.info("Total consumption from house: " + consumption);
        consumptionAverage.addValue(consumption);
        consumption = consumptionAverage.getAverage();
        logger.info("Average consumption from house: " + consumption);

        return power - consumption;
    }

    /**
     * Calculate the total expected consumption of all consumer devices
     * @param ConsumerList List of all consumers
     * @return Total expected consumption of all consumer devices
     */
    public Integer calculateTotalExpectedConsumption(List<SM_Consumer> ConsumerList){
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
            ioBrokerConsumerService.getActualConsumption(smConsumer);
        }
    }
    /**
     * Get the actual consumption of every consumer in the consumerList
     * @param houseConsumptionList List of all consumers
     */
    public void getTotalHouseConsumption(List<SM_HouseConsumption> houseConsumptionList){
        for (SM_HouseConsumption smHouseConsumption : houseConsumptionList) {
          ioBrokerHouseConsumptionService.getHouseConsumption(smHouseConsumption);
        }
    }
    /**
     * Check the actual consumption of every device to determine if the device is "on" of "off"
     * @param consumerList List of all consumers
     */
    public void setActualStatus(List<SM_Consumer> consumerList){
        for (SM_Consumer smConsumer : consumerList) {
            double powerOnStatusThreshold = 0.2 * smConsumer.getExpectedConsumption();
            if((smConsumer.getActualConsumption() != null) && ((double)smConsumer.getActualConsumption() > powerOnStatusThreshold)) {
                smConsumer.setStatus(powerOnStatus);
            } else {
                smConsumer.setStatus(powerOffStatus);
            }
        }
    }

    /**
     * Calculating the remaining on time
     * @param consumerList List of all consumers
     */
    public void setRemainingOnTime (List<SM_Consumer> consumerList) {
        long remainingTime = 0L;
        for (SM_Consumer smConsumer : consumerList) {
            if (smConsumer.getStatus().equals(powerOnStatus)) {
                remainingTime = smConsumer.getSwitchOnTime() + (smConsumer.getMinRunTime() * 60000) - Instant.now().toEpochMilli();
                remainingTime = remainingTime / 60000;
                System.out.println(remainingTime);
                if (remainingTime > 0L) {
                    smConsumer.setRemainingOnTime(remainingTime);
                } else {
                    smConsumer.setRemainingOnTime(0L);
                }
            } else smConsumer.setRemainingOnTime(0L);
        }
    }
    /**
     * Get the actual power of every producer in the producerList
     * @param producerList List of all producers
     */
    public void getActualPower(List<SM_Producer> producerList){
        for (SM_Producer smProducer : producerList) {
          ioBrokerProducerService.getActualPower(smProducer);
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
     *       <li>for each consumer which is turned on, and the available power is lower than 0 --> turn off device</li>
     *
     * @param producerList List of all producers
     * @param consumerList List of all consumers
     */
    public void powerBalancing(List<SM_Producer> producerList, List<SM_Consumer> consumerList, List<SM_HouseConsumption> houseConsumptionList){
        Integer totalPower = calculateTotalAvailablePower(producerList, houseConsumptionList );
        Integer expectedConsumption = calculateTotalExpectedConsumption(consumerList);
        remainingPower = totalPower;

        logger.info("Total power available: " + totalPower + " - " + "Total expected consumption: " + expectedConsumption);
        consumerList.sort(new SortPriority());
        for(SM_Consumer consumer : consumerList) {
            if(consumer.getStatus().equals(powerOnStatus) && consumer.getSwitchOnTime() == 0L){
                consumer.setSwitchOnTime(Instant.now().toEpochMilli());
            }
            if(((remainingPower > consumer.getExpectedConsumption()) && consumer.getStatus().equals(powerOffStatus) && consumer.getMode() == auto)
               || consumer.getMode() == permanentOn && consumer.getStatus().equals(powerOffStatus))  {
                ioBrokerConsumerService.setPowerCommand(consumer.getURL_powerOnCmd());
                consumer.setLastCommand(powerOnStatus);
                remainingPower -= consumer.getExpectedConsumption();
                consumer.setSwitchOnTime(Instant.now().toEpochMilli());
                logger.info("Set powerOn command to: " + consumer.getName());
                lastPowerONCommandLog = formatter.format(new Date()) + " : Set powerOn command to: " + consumer.getName();
            }
        }

        consumerList.sort(new SortPriorityInverse());
        for(SM_Consumer consumer : consumerList) {
            if(((remainingPower < 0) && (consumer.getStatus().equals(powerOnStatus) || consumer.getLastCommand().equals(powerOnStatus)) && consumer.getMode() == auto)
                    || (consumer.getMode() == permanentOff && consumer.getStatus().equals(powerOnStatus))) {
                if(((consumer.getSwitchOnTime() + (consumer.getMinRunTime() * 60000)) < (Instant.now().toEpochMilli())) || (consumer.getMode() == permanentOff)) {
                ioBrokerConsumerService.setPowerCommand(consumer.getURL_powerOffCmd());
                consumer.setLastCommand(powerOffStatus);
                logger.info("Set powerOff command to: " + consumer.getName());
                lastPowerOFFCommandLog = formatter.format(new Date()) + " : Set powerOff command to: " + consumer.getName();
                }
            }
        }
    }
}
