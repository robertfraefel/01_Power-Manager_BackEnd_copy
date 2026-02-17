package powerManager.Controller.StateMachine;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Entities.HouseConsumptionConfig;
import powerManager.Config.Entities.ProducerConfig;
import powerManager.Config.Repositories.ConfigRepository;
import powerManager.Config.Repositories.ConsumerRepository;
import powerManager.Config.Repositories.HouseConsumptionRepository;
import powerManager.Config.Repositories.ProducerRepository;
import powerManager.Controller.DTO.WebSystemOverviewDTO;
import powerManager.Controller.Entities.LastConfig;
import powerManager.Controller.IoBroker.IoBrokerConsumerService;
import powerManager.Controller.IoBroker.IoBrokerHouseConsumptionService;
import powerManager.Controller.IoBroker.IoBrokerProducerService;
import powerManager.Controller.LoadBalancer.LoadBalancer;
import powerManager.Controller.Repositories.LastConfigRepository;
import powerManager.Controller.StateMachine.Model.SM_Consumer;
import powerManager.Controller.StateMachine.Model.SM_HouseConsumption;
import powerManager.Controller.StateMachine.Model.SM_Producer;

import java.util.*;

import static powerManager.Constants.Constants.*;
/**
 *<h1>StateMachine</h1>
 * Run in an 5 second cycle.
 * <br>
 * <br>
 * <b>NOTE: Available states</b>
 * <pre>
 *  - WAIT
 *      * Wait for start command
 *  - INIT
 *      * Get all information from the database
 *  - RUNNING
 *      * Call Loadbalancer
 *  - STOPPED
 *
 *  </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   14.06.2023
 */
@Getter
@Setter
@Controller
public class StateMachine {

    public enum State{
        WAIT, INIT, RUNNING, STOPPED
    }

    private State actual_State;
    private boolean commandRun = false;
    private Long configId = 0L;

    private final ConfigRepository configRepository;
    private final ConsumerRepository consumerRepository;
    private final ProducerRepository producerRepository;
    private final LastConfigRepository lastConfigRepository;
    private final HouseConsumptionRepository houseConsumptionRepository;
    private final IoBrokerConsumerService ioBrokerConsumerService;
    private final IoBrokerProducerService ioBrokerProducerService;
    private final IoBrokerHouseConsumptionService ioBrokerHouseConsumptionService;
    private final LoadBalancer loadBalancer;

    List<SM_Consumer> consumerList = new ArrayList<>();
    List<SM_Producer> producerList = new ArrayList<>();
    List<SM_HouseConsumption> houseConsumptionList = new ArrayList<>();

    @Autowired
    public StateMachine(ConfigRepository configRepository,
                        ConsumerRepository consumerRepository,
                        ProducerRepository producerRepository,
                        LastConfigRepository lastConfigRepository,
                        HouseConsumptionRepository houseConsumptionRepository,
                        IoBrokerConsumerService ioBrokerConsumerService,
                        IoBrokerProducerService ioBrokerProducerService,
                        IoBrokerHouseConsumptionService ioBrokerHouseConsumptionService,
                        LoadBalancer loadBalancer)
    {
        this.configRepository = configRepository;
        this.consumerRepository = consumerRepository;
        this.producerRepository = producerRepository;
        this.lastConfigRepository = lastConfigRepository;
        this.houseConsumptionRepository = houseConsumptionRepository;
        this.ioBrokerConsumerService = ioBrokerConsumerService;
        this.ioBrokerProducerService = ioBrokerProducerService;
        this.ioBrokerHouseConsumptionService = ioBrokerHouseConsumptionService;
        this.loadBalancer = loadBalancer;
        this.actual_State = State.WAIT;  //Start state
    }
    @Scheduled(fixedRate = 5000)
    public void updateState() {
        switch (actual_State) {
            case WAIT -> StateWait();
            case INIT -> StateInit();
            case RUNNING -> StateRunning();
            case STOPPED -> StateStopped();
        }
    }

    /**
     * State Wait. Wait for a manual command to start the load balancer.
     * <br>
     * If a config was loaded before, load last config and start load balancer
     */
    private void StateWait(){
        if(commandRun) {
            LastConfig lastConfig = new LastConfig(configId, configRepository.findById(configId).get().getName());
            lastConfigRepository.deleteAll();
            lastConfigRepository.save(lastConfig);
            actual_State = State.INIT;
            }

        List<LastConfig> lastConfig = lastConfigRepository.findAll();
        if(!lastConfig.isEmpty()){
            configId = lastConfig.get(0).getId();
            commandRun = true;
            actual_State = State.INIT;
        }

    }
    /**
     * State Init. Get all information from the database and generate new list of consumer, producer and houseConsumption devices
     */
    private void StateInit() {
        if (commandRun) {
            consumerList.clear();
            List<ConsumerConfig> allConsumer = consumerRepository.findConsumersByConfigurationsId(configId);
            for (ConsumerConfig consumer : allConsumer) {
                consumerList.add(
                        new SM_Consumer(
                                consumer.getId(),
                                consumer.getName(),
                                consumer.getPriority(),
                                consumer.getExpectedConsumption(),
                                consumer.getMinRunTime(),
                                consumer.getURL_powerOnCmd(),
                                consumer.getURL_powerOffCmd(),
                                consumer.getURL_actualConsumption(),
                                0,
                                powerOffStatus,
                                0L,
                                0L,
                                consumer.getMode() == null ? auto : consumer.getMode(),
                                powerOnStatus

                        )
                );
            }
            producerList.clear();
            List<ProducerConfig> allProducer = producerRepository.findProducersByConfigurationsId(configId);
            for (ProducerConfig producer : allProducer) {
                producerList.add(
                        new SM_Producer(
                                producer.getId(),
                                producer.getName(),
                                producer.getURL_actualPower(),
                                producer.getURL_actualConsumption(),
                                0,
                                powerOffStatus
                        )
                );
            }
            houseConsumptionList.clear();
            List<HouseConsumptionConfig> allHouseConsumption = houseConsumptionRepository.findHouseConsumptionByConfigurationsId(configId);
            for (HouseConsumptionConfig houseConsumption : allHouseConsumption) {
                houseConsumptionList.add(
                        new SM_HouseConsumption(
                                houseConsumption.getId(),
                                houseConsumption.getName(),
                                houseConsumption.getURL_totalConsumption(),
                                0
                        )
                );
            }
            actual_State = State.RUNNING;

        } else actual_State = State.STOPPED;
    }
    /**
     * State Running. Run the loadbalancer
     */
    private void StateRunning() {
        if (commandRun) {
            loadBalancer.getActualConsumption(consumerList);
            loadBalancer.setActualStatus(consumerList);
            loadBalancer.setRemainingOnTime(consumerList);
            loadBalancer.getActualPower(producerList);
            loadBalancer.getTotalHouseConsumption(houseConsumptionList);
            loadBalancer.powerBalancing(producerList,consumerList, houseConsumptionList);

        }
        else actual_State = State.STOPPED;
    }
    /**
     * State Stop. Go to State Wait
     */
    private void StateStopped(){
        actual_State = State.WAIT;
    }

    public void ModeChange(Long consumerID, Integer mode){
        for(SM_Consumer consumer : consumerList){
            if (Objects.equals(consumer.getId(), consumerID)){
                consumer.setMode(mode);
            }
        }
    }

    public WebSystemOverviewDTO getSystemOverview() {
        List<LastConfig> lastConfig = lastConfigRepository.findAll();
        if (!lastConfig.isEmpty() && actual_State == State.RUNNING) {
            return new WebSystemOverviewDTO(
                    lastConfig.get(0).getName(),
                    loadBalancer.getPower(),
                    loadBalancer.getConsumption(),
                    loadBalancer.getRemainingPower(),
                    loadBalancer.getLastPowerONCommandLog(),
                    loadBalancer.getLastPowerOFFCommandLog()
            );
        }
        return null;
    }

}
