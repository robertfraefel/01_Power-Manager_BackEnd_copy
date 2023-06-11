package powerManager.Config.Service;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import powerManager.Config.DTO.ConfigDTO;
import powerManager.Config.Entities.Config;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Entities.ProducerConfig;
import powerManager.Config.Exception.ConfigAlreadyExistsException;
import powerManager.Config.Exception.ConfigNotFoundException;
import powerManager.Config.Repositories.ConfigRepository;
import powerManager.Config.Repositories.ConsumerRepository;
import powerManager.Config.Repositories.ProducerRepository;

import java.util.ArrayList;
import java.util.List;
/**
 *<h1>Config service</h1>
 * Handles the the configurations. Configurations can be added and deleted
 * <br>
 * Producer and consumer can be assigned to a configuration
 * <br>
 * <br>
 * <b>NOTE: Configurations will be stored at the database</b>
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   11.06.2023
 */

//LOMBOK
@NoArgsConstructor
@Setter
@Getter
@ToString

@Service
public class ConfigService {
    private ConfigRepository configRepository;
    private ConsumerRepository consumerRepository;
    private ProducerRepository producerRepository;

    @Autowired
    public ConfigService(ConfigRepository configRepository, ConsumerRepository consumerRepository, ProducerRepository producerRepository) {
        this.configRepository = configRepository;
        this.consumerRepository = consumerRepository;
        this.producerRepository = producerRepository;
    }

    public String addConfig(Config config) {

        boolean configExists = configRepository.findById(config.getId()).isPresent();
        if(configExists){
            throw new ConfigAlreadyExistsException("Configuration ID already exists");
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

    public ConfigDTO getConfigDTO(Long configId){
        Config config = configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("Get not succesfull: config with id =" + configId + " not found"));
        return new ConfigDTO(config.getId(), config.getName());
    }

    public List<ConfigDTO> getAllConfigDTO(){
        List<Config> allConfigs = configRepository.findAll();
        List<ConfigDTO> allConfigDTO = new ArrayList<>();
        for(Config config : allConfigs) {
            allConfigDTO.add(new ConfigDTO(config.getId(), config.getName()));
        }
        return allConfigDTO;
    }

    public void addConsumer(Long configId, Long consumerId){
        Config config = configRepository.findById(configId).orElseThrow();
        ConsumerConfig consumer = consumerRepository.findById(consumerId).orElseThrow();
        config.addConsumer(consumer);
        configRepository.save(config);
    }

    public void addProducer(Long configId, Long producerId){
        Config config = configRepository.findById(configId).orElseThrow();
        ProducerConfig producer = producerRepository.findById(producerId).orElseThrow();
        config.addProducer(producer);
        configRepository.save(config);
    }

    public void deleteConsumer(Long configId,Long consumerId){
        Config config = configRepository.findById(configId).orElseThrow();
        ConsumerConfig consumer = consumerRepository.findById(consumerId).orElseThrow();
        config.deleteConsumerFromConfig(consumer);
        configRepository.save(config);
    }

    public void deleteProducer(Long configId,Long producerId){
        Config config = configRepository.findById(configId).orElseThrow();
        ProducerConfig producer = producerRepository.findById(producerId).orElseThrow();
        config.deleteProducerFromConfig(producer);
        configRepository.save(config);
    }

}