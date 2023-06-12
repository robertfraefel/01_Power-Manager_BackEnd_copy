package powerManager.Config.Service;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import powerManager.Config.DTO.ConsumerDTO;
import powerManager.Config.DTO.ConsumerToDTO;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Exception.ConsumerNotFoundException;
import powerManager.Config.Repositories.ConsumerRepository;

import java.util.ArrayList;
import java.util.List;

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

        boolean consumerExists = consumerRepository.findById(consumer.getId()).isPresent();
        if(consumerExists){
            return ResponseEntity.badRequest().body("Consumer ID already exists");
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
                consumerDTO.getURL_actualConsumption()
                )
        );
    }

    public ResponseEntity<ConsumerDTO> getConsumerDTO(Long consumerId){
        ConsumerConfig consumer = consumerRepository.findById(consumerId)
                .orElseThrow(()-> new ConsumerNotFoundException("Get not succesfull: consumer with id =" + consumerId + " not found"));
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
}
