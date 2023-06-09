package powerManager.Controller.StateMachine;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Entities.ProducerConfig;
import powerManager.Config.Repositories.ConfigRepository;
import powerManager.Config.Repositories.ConsumerRepository;
import powerManager.Config.Repositories.ProducerRepository;
import powerManager.Controller.IoBroker.Service.IoBrokerConsumerService;
import powerManager.Controller.IoBroker.Service.IoBrokerProducerService;
import powerManager.Controller.LoadBalancer.LoadBalancer;
import powerManager.Controller.StateMachine.Model.SM_Consumer;
import powerManager.Controller.StateMachine.Model.SM_Producer;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Controller
public class StateMachine {

    public enum State{
        WAIT, INIT, RUNNING, STOPPED
    }

    private State actual_State;
    private boolean commandRun;
    private Long configId = 0L;

    private final ConfigRepository configRepository;
    private final ConsumerRepository consumerRepository;
    private final ProducerRepository producerRepository;
    private final IoBrokerConsumerService ioBrokerConsumerService;
    private final IoBrokerProducerService ioBrokerProducerService;
    private final LoadBalancer loadBalancer;

    List<SM_Consumer> consumerList = new ArrayList<>();
    List<SM_Producer> producerList = new ArrayList<>();

    @Autowired
    public StateMachine(ConfigRepository configRepository,
                        ConsumerRepository consumerRepository,
                        ProducerRepository producerRepository,
                        IoBrokerConsumerService ioBrokerConsumerService,
                        IoBrokerProducerService ioBrokerProducerService,
                        LoadBalancer loadBalancer)
    {
        this.configRepository = configRepository;
        this.consumerRepository = consumerRepository;
        this.producerRepository = producerRepository;
        this.ioBrokerConsumerService = ioBrokerConsumerService;
        this.ioBrokerProducerService = ioBrokerProducerService;
        this.loadBalancer = loadBalancer;
        this.actual_State = State.WAIT;  //Start state
    }
    @Scheduled(fixedRate = 5000)
    public void updateState() {
        System.out.println(actual_State);
        switch (actual_State){
            case WAIT:
                StateWait();
                break;
            case INIT:
                StateInit();
                break;
            case RUNNING:
                StateRunning();
                break;
            case STOPPED:
                StateStopped();
                break;

        }
    }
    private void StateWait(){
        if(commandRun) {
              actual_State = State.INIT;
            }

    }
    private void StateInit() {
        if (commandRun) {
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
                                "off",
                                System.currentTimeMillis()
                        )
                );
            }
            List<ProducerConfig> allProducer = producerRepository.findProducersByConfigurationsId(configId);
            for (ProducerConfig producer : allProducer) {
                producerList.add(
                        new SM_Producer(
                                producer.getId(),
                                producer.getName(),
                                producer.getURL_actualPower(),
                                producer.getURL_actualConsumption(),
                                0,
                                "off"
                        )
                );
            }
            actual_State = State.RUNNING;

        } else actual_State = State.STOPPED;
    }
    private void StateRunning() {
        if (commandRun) {
            loadBalancer.setActualConsumption(consumerList);
            loadBalancer.setActualStatus(consumerList);
            loadBalancer.getActualPower(producerList);
            loadBalancer.powerBalancing(producerList,consumerList);

        }
        else actual_State = State.STOPPED;
    }
    private void StateStopped(){
        actual_State = State.WAIT;
    }
    /*public ResponseEntity<String> setConfigId(Long id){
        if(!this.commandRun) {
            boolean configExists = configRepository.findById(id).isPresent();
            if (configExists) {
                this.configId = id;
                return ResponseEntity.status(HttpStatus.OK).body("ID " + id + " activated");
            } else {
                this.configId = 0L;
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID " + id + " not found");
            }
        }
        else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Controller already running. Stop controller to activate new configuration");
        }
    }*/
    /*public ResponseEntity<String> setCommandRun(boolean command){
        if (command) {
            if (this.configId > 0) {
                this.commandRun = true;
                return ResponseEntity.status(HttpStatus.OK).body("OK");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No config loaded");
            }
        }
        else{
            this.commandRun = false;
            return ResponseEntity.status(HttpStatus.OK).body("OK");
        }
    }*/

}
