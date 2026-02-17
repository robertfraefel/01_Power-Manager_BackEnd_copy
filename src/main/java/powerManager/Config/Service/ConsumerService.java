package powerManager.Config.Service;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import powerManager.Config.DTO.ConsumerDTO;
import powerManager.Config.DTO.ConsumerToDTO;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Exception.ConsumerNotFoundException;
import powerManager.Config.Repositories.ConsumerRepository;

import java.util.*;

import static powerManager.Constants.Constants.auto;

/**
 *<h1>Consumer Service </h1>
 * Handles the the consumer devices. Consumer devices can be added updated and deleted
 * <br>
 * <br>
 * <b>NOTE: Consumer devices will be stored at the database</b>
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
public class ConsumerService {

    private ConsumerRepository consumerRepository;

    @Autowired
    public ConsumerService(ConsumerRepository consumerRepository) {
        this.consumerRepository = consumerRepository;
    }

    public ResponseEntity<?> addConsumer(ConsumerConfig consumer){
        Map<String, String> data = new HashMap<>();

        boolean consumerExists = consumerRepository.findById(consumer.getId()).isPresent();
        if(consumerExists){
            data.put("message", "Consumer ID already exists");
            return new ResponseEntity<>(data,HttpStatus.BAD_REQUEST);
        }
        consumerRepository.save(consumer);
        return ResponseEntity.ok(consumer);
    }

    public ResponseEntity<?> addConsumerDTO (ConsumerDTO consumerDTO){
        return addConsumer(new ConsumerConfig(
                consumerDTO.getId(),
                consumerDTO.getName(),
                consumerDTO.getPriority(),
                consumerDTO.getExpectedConsumption(),
                consumerDTO.getMinRunTime(),
                consumerDTO.getURL_powerOnCmd(),
                consumerDTO.getURL_powerOffCmd(),
                consumerDTO.getURL_actualConsumption(),
                consumerDTO.getMode() == null ? auto : consumerDTO.getMode()
                )
        );
    }

    public ResponseEntity<ConsumerDTO> getConsumerDTO(Long consumerId){
        ConsumerConfig consumer = consumerRepository.findById(consumerId)
                .orElseThrow(()-> new ConsumerNotFoundException("Get not successful: consumer with id =" + consumerId + " not found"));
        return ResponseEntity.ok(ConsumerToDTO.fromDomain(consumer));
    }

    public ResponseEntity<List<ConsumerDTO>> getAllConsumerWithConfigId(Long configId){
        List<ConsumerConfig> allConsumer = consumerRepository.findConsumersByConfigurationsId(configId);
        List<ConsumerDTO> allConsumerDTO = new ArrayList<>();
        for( ConsumerConfig consumer : allConsumer){
            allConsumerDTO.add(ConsumerToDTO.fromDomain(consumer));
        }
        return ResponseEntity.ok(allConsumerDTO);
    }

    public ResponseEntity<List<ConsumerDTO>> getAllConsumerDTO(){
        List<ConsumerConfig> allConsumer = consumerRepository.findAll();
        List<ConsumerDTO> allConsumerDTO = new ArrayList<>();
        for( ConsumerConfig consumer : allConsumer){
            allConsumerDTO.add(ConsumerToDTO.fromDomain(consumer));
        }
        return ResponseEntity.ok(allConsumerDTO);
    }

    public ResponseEntity<?> updateConsumer(Long consumerId, ConsumerDTO consumerDTO){
        if(consumerDTO.getId() != null && !consumerDTO.getId().equals(consumerId))
            return new ResponseEntity<>( "Path variable of id is not equal to consumer id", HttpStatus.CONFLICT );

        Optional<ConsumerConfig> maybeConfig = consumerRepository.findById(consumerId);
        if ( maybeConfig.isEmpty() )
            return new ResponseEntity<>( "Unable to update consumer with given id " + consumerId,HttpStatus.NOT_FOUND );

        ConsumerConfig consumer = consumerRepository.findById(consumerId).orElseThrow();

        consumer.setId(consumerDTO.getId());
        consumer.setName(consumerDTO.getName());
        consumer.setPriority(consumerDTO.getPriority());
        consumer.setExpectedConsumption(consumerDTO.getExpectedConsumption());
        consumer.setMinRunTime(consumerDTO.getMinRunTime());
        consumer.setURL_powerOnCmd(consumerDTO.getURL_powerOnCmd());
        consumer.setURL_powerOffCmd(consumerDTO.getURL_powerOffCmd());
        consumer.setURL_actualConsumption(consumerDTO.getURL_actualConsumption());
        consumer.setMode(consumerDTO.getMode() == null ? auto : consumerDTO.getMode());

        consumerRepository.save(consumer);
        return ResponseEntity.ok(ConsumerToDTO.fromDomain(consumer));
    }

    public ResponseEntity<?> deleteConsumer(Long consumerId){
        Optional<ConsumerConfig> maybeConfig = consumerRepository.findById(consumerId);
        if ( maybeConfig.isEmpty() )
            return ResponseEntity.notFound().build();

        ConsumerConfig consumer = consumerRepository.findById(consumerId).orElseThrow();
        if(consumer.getConfigurations().isEmpty()){
            consumerRepository.deleteById(consumerId);
            return ResponseEntity.ok(ConsumerToDTO.fromDomain(consumer));
        }
        return ResponseEntity.badRequest().build();
    }
}
