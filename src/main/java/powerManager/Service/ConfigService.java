package powerManager.Service;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import powerManager.DTO.ConfigDTO;
import powerManager.Entities.Config;
import powerManager.Entities.Consumer;
import powerManager.Entities.Producer;
import powerManager.Repositories.ConfigRepository;
import powerManager.Repositories.ConsumerRepository;
import powerManager.Repositories.ProducerRepository;


//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString

@Service
public class ConfigService {
    @Autowired
    private ConfigRepository configRepository;
    @Autowired
    private ConsumerRepository consumerRepository;
    @Autowired
    private ProducerRepository producerRepository;

    public String addConfig(Config config){

        boolean producerExists = configRepository.findById(config.getId()).isPresent();
        if(producerExists){
            throw new IllegalStateException("Configuration ID already exists");
        }

        configRepository.save(config);
        return "Configuration added";

    }
    public String addConfigDTO(ConfigDTO configDTO) {
        return addConfig(new Config(
                configDTO.getId(),
                configDTO.getName()
                )
        );
    }

    public void addConsumer(Long configId, Long consumerId){
        Config config = configRepository.findById(configId).orElseThrow();
        Consumer consumer = consumerRepository.findById(consumerId).orElseThrow();
        config.addConsumer(consumer);
        configRepository.save(config);
    }
    public void addProducer(Long configId, Long producerId){
        Config config = configRepository.findById(configId).orElseThrow();
        Producer producer = producerRepository.findById(producerId).orElseThrow();
        config.addProducer(producer);
        configRepository.save(config);
    }
}