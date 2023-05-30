package powerManager.IoBroker.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Entities.ProducerConfig;
import powerManager.Config.Repositories.ConsumerRepository;
import powerManager.Config.Repositories.ProducerRepository;
import powerManager.IoBroker.Model.Consumer;
import powerManager.IoBroker.Model.Producer;
import powerManager.IoBroker.Service.IoBrokerConsumerService;
import powerManager.IoBroker.Service.IoBrokerProducerService;


import java.util.ArrayList;
import java.util.List;

@Controller
public class IoBrokerController {
    private final ConsumerRepository consumerRepository;
    private final ProducerRepository producerRepository;
    private final IoBrokerConsumerService ioBrokerConsumerService;
    private final IoBrokerProducerService ioBrokerProducerService;

    @Autowired
    public IoBrokerController(ConsumerRepository consumerRepository, ProducerRepository producerRepository, IoBrokerConsumerService ioBrokerConsumerService, IoBrokerProducerService ioBrokerProducerService) {
        this.consumerRepository = consumerRepository;
        this.producerRepository = producerRepository;
        this.ioBrokerConsumerService = ioBrokerConsumerService;
        this.ioBrokerProducerService = ioBrokerProducerService;
    }

    public List<Consumer> getConsumerFromIoBroker(long configId){
        List<Consumer> createdConsumers = new ArrayList<>();
        List<ConsumerConfig> allConsumer = consumerRepository.findConsumersByConfigurationsId(configId);
        for (ConsumerConfig consumer : allConsumer) {
            Consumer newConsumer = ioBrokerConsumerService.getActualConsumption(consumer.getURL_actualConsumption());
            newConsumer.setName(consumer.getName());
            newConsumer.setStatus("ON");
            createdConsumers.add(newConsumer);
        }
        return createdConsumers;
    }
    public List<Producer> getProducerFromIoBroker(long configId){
        List<Producer> createdProducer = new ArrayList<>();
        List<ProducerConfig> allProducer = producerRepository.findProducersByConfigurationsId(configId);
        for (ProducerConfig producer : allProducer) {
            Producer newProducer = ioBrokerProducerService.getActualPower(producer.getURL_actualPower());
            newProducer.setName(producer.getName());
            createdProducer.add(newProducer);
        }
        return createdProducer;
    }
}
