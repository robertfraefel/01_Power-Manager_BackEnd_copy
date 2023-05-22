package powerManager.Service;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import powerManager.DTO.ConsumerDTO;
import powerManager.Entities.Consumer;
import powerManager.Repositories.ConsumerRepository;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString

@Service
public class ConsumerService {
    @Autowired
    private ConsumerRepository consumerRepository;

    public String addConsumer(Consumer consumer){

        boolean consumerExists = consumerRepository.findById(consumer.getId()).isPresent();
        if(consumerExists){
            throw new IllegalStateException("Consumer ID already exists");
        }

        consumerRepository.save(consumer);
        return "Consumer added";
    }

    public String addConsumerDTO (ConsumerDTO consumerDTO){
        return addConsumer(new Consumer(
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


}
