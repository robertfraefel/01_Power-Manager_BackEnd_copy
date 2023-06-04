package powerManager.Controller.StateMachine;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Entities.ProducerConfig;
import powerManager.Config.Repositories.ConfigRepository;
import powerManager.Config.Repositories.ConsumerRepository;
import powerManager.Config.Repositories.ProducerRepository;
import powerManager.Controller.IoBroker.Service.IoBrokerConsumerService;
import powerManager.Controller.IoBroker.Service.IoBrokerProducerService;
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
    private Long configId = 0L;

    private final ConfigRepository configRepository;
    private final ConsumerRepository consumerRepository;
    private final ProducerRepository producerRepository;
    private final IoBrokerConsumerService ioBrokerConsumerService;
    private final IoBrokerProducerService ioBrokerProducerService;

    List<SM_Consumer> consumerList = new ArrayList<>();
    List<SM_Producer> producerList = new ArrayList<>();

    @Autowired
    public StateMachine(ConfigRepository configRepository,
                        ConsumerRepository consumerRepository,
                        ProducerRepository producerRepository,
                        IoBrokerConsumerService ioBrokerConsumerService,
                        IoBrokerProducerService ioBrokerProducerService)
    {
        this.configRepository = configRepository;
        this.consumerRepository = consumerRepository;
        this.producerRepository = producerRepository;
        this.ioBrokerConsumerService = ioBrokerConsumerService;
        this.ioBrokerProducerService = ioBrokerProducerService;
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
        if(configId > 0) {
            boolean configExists = configRepository.findById(configId).isPresent();
            if (configExists) {
                actual_State = State.INIT;
            }
            else{
                System.out.println("Config not exists");}
        }

    }
    private void StateInit() {
        if (configId != 0) {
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
        if (configId != 0) {
            for (SM_Consumer smConsumer : consumerList) {
                smConsumer
                        .setActualConsumption(
                                ioBrokerConsumerService
                                        .getActualConsumption(
                                                smConsumer
                                                        .getURL_actualConsumption()));

            }
            for (SM_Producer smProducer : producerList) {
                smProducer
                        .setActualPower(
                                ioBrokerProducerService
                                        .getActualPower(
                                                smProducer
                                                        .getURL_actualPower()));

            }
        }
        else actual_State = State.STOPPED;
    }
    private void StateStopped(){
        actual_State = State.WAIT;
    }

}
