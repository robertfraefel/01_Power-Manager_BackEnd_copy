package powerManager.Config.Service;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import powerManager.Config.DTO.ConsumerDTO;
import powerManager.Config.DTO.ConsumerToDTO;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Entities.ProducerConfig;
import powerManager.Config.Repositories.ProducerRepository;
import powerManager.Config.DTO.ProducerDTO;
import powerManager.Config.DTO.ProducerToDTO;
import powerManager.Config.Exception.ProducerNotFoundException;

import java.util.ArrayList;
import java.util.List;

//LOMBOK
@NoArgsConstructor
@Setter
@Getter
@ToString

@Service
public class ProducerService {
    private ProducerRepository producerRepository;

    @Autowired
    public ProducerService(ProducerRepository producerRepository) {
        this.producerRepository = producerRepository;
    }

    public String addProducer(ProducerConfig producer){

        boolean producerExists = producerRepository.findById(producer.getId()).isPresent();
        if(producerExists){
            throw new ProducerNotFoundException("Producer ID already exists");
        }

        producerRepository.save(producer);
        return "Producer added";
    }

    public String addProducerDTO (ProducerDTO producerDTO) {
        return addProducer(new ProducerConfig(
                producerDTO.getId(),
                producerDTO.getName(),
                producerDTO.getURL_actualPower(),
                producerDTO.getURL_actualConsumption()
                )
        );
    }

    public ProducerDTO getProducerDTO(Long producerId){
        ProducerConfig producer = producerRepository.findById(producerId)
                .orElseThrow(()-> new ProducerNotFoundException("Get not succesfull: producer with id =" + producerId + " not found"));;
        return ProducerToDTO.fromDomain(producer);
    }

    public List<ProducerDTO> getAllProducerWithConfigId(Long configId){
        List<ProducerConfig> allProducer = producerRepository.findProducersByConfigurationsId(configId);
        List<ProducerDTO> allProducerDTO = new ArrayList<>();
        for( ProducerConfig producer : allProducer){
            allProducerDTO.add(ProducerToDTO.fromDomain(producer));
        }
        return allProducerDTO;
    }
    public List<ProducerDTO> getAllProducerDTO(){
        List<ProducerConfig> allProducer  = producerRepository.findAll();
        List<ProducerDTO> allProducerDTO = new ArrayList<>();
        for( ProducerConfig producer : allProducer){
            allProducerDTO.add(ProducerToDTO.fromDomain(producer));
        }
        return allProducerDTO;
    }
}