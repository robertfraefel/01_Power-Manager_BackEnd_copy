package powerManager.Service;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import powerManager.DTO.ProducerDTO;
import powerManager.Entities.Producer;
import powerManager.Repositories.ProducerRepository;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString

@Service
public class ProducerService {
    @Autowired
    private ProducerRepository producerRepository;

    public String addProducer(Producer producer){

        boolean producerExists = producerRepository.findById(producer.getId()).isPresent();
        if(producerExists){
            throw new IllegalStateException("Producer ID already exists");
        }

        producerRepository.save(producer);
        return "Producer added";
    }
    public String addProducerDTO (ProducerDTO producerDTO) {
        return addProducer(new Producer(
                producerDTO.getId(),
                producerDTO.getName(),
                producerDTO.getURL_actualPower(),
                producerDTO.getURL_actualConsumption()
                )
        );
    }
}