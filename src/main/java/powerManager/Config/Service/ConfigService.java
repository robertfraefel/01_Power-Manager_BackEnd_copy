package powerManager.Config.Service;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import powerManager.Config.DTO.ConfigDTO;
import powerManager.Config.DTO.ConfigToDTO;
import powerManager.Config.Entities.Config;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Entities.HouseConsumptionConfig;
import powerManager.Config.Entities.ProducerConfig;
import powerManager.Config.Exception.*;
import powerManager.Config.Repositories.ConfigRepository;
import powerManager.Config.Repositories.ConsumerRepository;
import powerManager.Config.Repositories.HouseConsumptionRepository;
import powerManager.Config.Repositories.ProducerRepository;

import java.util.*;

/**
 *<h1>Config Service</h1>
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
    private HouseConsumptionRepository houseConsumptionRepository;

    @Autowired
    public ConfigService(ConfigRepository configRepository, ConsumerRepository consumerRepository, ProducerRepository producerRepository, HouseConsumptionRepository houseConsumptionRepository) {
        this.configRepository = configRepository;
        this.consumerRepository = consumerRepository;
        this.producerRepository = producerRepository;
        this.houseConsumptionRepository = houseConsumptionRepository;
    }

    public ResponseEntity<?> addConfig(Config config) {
        Map<String, String> data = new HashMap<>();

        boolean configExists = configRepository.findById(config.getId()).isPresent();
        if(configExists){
            data.put("message", "Configuration ID already exists");
            return new ResponseEntity<>(data,HttpStatus.BAD_REQUEST);
        }
        configRepository.save(config);
        return ResponseEntity.ok(config);
    }

    public ResponseEntity<?> addConfigDTO(ConfigDTO configDTO) {
        return addConfig(new Config(
                    configDTO.getId(),
                    configDTO.getName()
                    )
        );
    }

    public ResponseEntity<ConfigDTO> getConfigDTO(Long configId){
        Config config = configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("Get not successful: config with id =" + configId + " not found"));
        return ResponseEntity.ok(new ConfigDTO(config.getId(), config.getName()));
    }

    public ResponseEntity<List<ConfigDTO>> getAllConfigDTO(){
        List<Config> allConfigs = configRepository.findAll();
        List<ConfigDTO> allConfigDTO = new ArrayList<>();
        for(Config config : allConfigs) {
            allConfigDTO.add(new ConfigDTO(config.getId(), config.getName()));
        }
        return ResponseEntity.ok(allConfigDTO);
    }

    public ResponseEntity<?> addConsumer(Long configId, Long consumerId){
        Config config = configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("Allocation of consumer not successful: config with id = " + configId + " not found"));
        ConsumerConfig consumer = consumerRepository.findById(consumerId)
                .orElseThrow(() -> new ConsumerNotFoundException("Allocation of consumer not successful: consumer with id = " + consumerId + " not found"));
        if (!config.findConsumerFromConfig(consumer)) {
            config.addConsumer(consumer);
            configRepository.save(config);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else
            throw new ConsumerNotFoundException("Allocation of consumer not successful: consumer with id = " + consumerId + " already assigned to config with id " + configId);
    }

    public ResponseEntity<?> addProducer(Long configId, Long producerId){
        Config config = configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("Allocation of producer not successful: config with id = " + configId + " not found"));
        ProducerConfig producer = producerRepository.findById(producerId)
                .orElseThrow(() -> new ProducerNotFoundException("Allocation of producer not successful: producer with id = " + producerId + " not found"));
        if (!config.findProducerFromConfig(producer)) {
            config.addProducer(producer);
            configRepository.save(config);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else
            throw new ProducerNotFoundException("Allocation of producer not successful: producer with id = " + producerId + " already assigned to config with id " + configId);
    }

    public ResponseEntity<?> addHouseConsumption(Long configId, Long houseConsumptionId){
        Config config = configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("Allocation of houseConsumption not successful: config with id = " + configId + " not found"));
        HouseConsumptionConfig houseConsumption = houseConsumptionRepository.findById(houseConsumptionId)
                .orElseThrow(()-> new HouseConsumptionNotFoundException("Allocation of houseConsumption not successful: house consumption with id = " + houseConsumptionId + " not found"));
        if(!config.findHouseConsumptionFromConfig(houseConsumption)) {
            config.addHouseConsumption(houseConsumption);
            configRepository.save(config);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else
            throw new HouseConsumptionNotFoundException("Allocation of houseConsumption not successful: houseConsumption with id = " + houseConsumptionId + " already assigned to config with id " + configId);
    }

    public ResponseEntity<?> findAllConsumerById(Long configId){
        configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("The query was not successful: config with id = " + configId + " not found"));
        List<ConsumerConfig> consumerList = consumerRepository.findConsumersByConfigurationsId(configId);
        return ResponseEntity.ok(consumerList);
    }

    public ResponseEntity<?> findAllProducersById(Long configId){
        configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("The query was not successful: config with id = " + configId + " not found"));
        List<ProducerConfig> producerList = producerRepository.findProducersByConfigurationsId(configId);
        return ResponseEntity.ok(producerList);
    }

    public ResponseEntity<?> findAllHouseConsumptionsById(Long configId){
        configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("The query was not successful: config with id = " + configId + " not found"));
        List<HouseConsumptionConfig> houseConsumptionList = houseConsumptionRepository.findHouseConsumptionByConfigurationsId(configId);
        return ResponseEntity.ok(houseConsumptionList);
    }

    public ResponseEntity<?> deleteConsumer(Long configId,Long consumerId){
            Config config = configRepository.findById(configId)
                    .orElseThrow(()-> new ConfigNotFoundException("Delete of consumer not successful: config with id = " + configId + " not found"));
        ConsumerConfig consumer = consumerRepository.findById(consumerId)
                .orElseThrow(() -> new ConsumerNotFoundException("Delete of consumer not successful: consumer with id = " + consumerId + " not found"));
        config.deleteConsumerFromConfig(consumer);
        configRepository.save(config);
        return new ResponseEntity<>( HttpStatus.OK);
    }

    public ResponseEntity<?> deleteProducer(Long configId,Long producerId){
        Config config = configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("Delete of producer not successful: config with id = " + configId + " not found"));
        ProducerConfig producer = producerRepository.findById(producerId)
                .orElseThrow(() -> new ProducerNotFoundException("Delete of producer not successful: producer with id = " + producerId + " not found"));
        config.deleteProducerFromConfig(producer);
        configRepository.save(config);
        return new ResponseEntity<>( HttpStatus.OK);
    }

    public ResponseEntity<?> deleteHouseConsumption(Long configId,Long houseConsumptionId){
        Config config = configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("Delete of House consumption not successful: config with id = " + configId + " not found"));
        HouseConsumptionConfig houseConsumption = houseConsumptionRepository.findById(houseConsumptionId)
                .orElseThrow(()-> new HouseConsumptionNotFoundException("Delete of house consumption not successful: house consumption with id = " + houseConsumptionId + " not found"));
        config.deleteHouseConsumptionFromConfig(houseConsumption);
        configRepository.save(config);
        return new ResponseEntity<>( HttpStatus.OK);
    }

    public ResponseEntity<?> updateConfig(Long ConfigId, ConfigDTO configDTO){
           if(configDTO.getId() != null && !configDTO.getId().equals(ConfigId))
            return new ResponseEntity<>( "Path variable of id is not equal to config id",HttpStatus.CONFLICT );

           Optional<Config> maybeConfig = configRepository.findById(ConfigId);
        if ( maybeConfig.isEmpty() )
                return new ResponseEntity<>( "Unable to update config with given id " + ConfigId,HttpStatus.NOT_FOUND );

        Config config = configRepository.findById(ConfigId).orElseThrow();
        config.setId(config.getId());
        config.setName(configDTO.getName());

        configRepository.save(config);

        return ResponseEntity.ok(ConfigToDTO.fromDomain(config));
    }

    public ResponseEntity<?> deleteConfig(Long configId){
        Config config = configRepository.findById(configId)
                .orElseThrow(()-> new ConfigNotFoundException("Delete of consumer not successful: config with id = " + configId + " not found"));
        configRepository.delete(config);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}