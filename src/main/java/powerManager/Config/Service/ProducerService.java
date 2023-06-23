package powerManager.Config.Service;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import powerManager.Config.Entities.ProducerConfig;
import powerManager.Config.Repositories.ProducerRepository;
import powerManager.Config.DTO.ProducerDTO;
import powerManager.Config.DTO.ProducerToDTO;
import powerManager.Config.Exception.ProducerNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
                .orElseThrow(()-> new ProducerNotFoundException("Get not succesfull: producer with id =" + producerId + " not found"));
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

    public ResponseEntity<?> updateProducer(Long producerId, ProducerDTO producerDTO){
        if(producerDTO.getId() != null && !producerDTO.getId().equals(producerId))
            return new ResponseEntity<>( "Path variable of id is not equal to producer id", HttpStatus.CONFLICT );

        Optional<ProducerConfig> maybeConfig = producerRepository.findById(producerId);
        if ( maybeConfig.isEmpty() )
            return new ResponseEntity<>( "Unable to update producer with given id " + producerId,HttpStatus.NOT_FOUND );

        ProducerConfig producer = new ProducerConfig(
                producerDTO.getId(),
                producerDTO.getName(),
                producerDTO.getURL_actualPower(),
                producerDTO.getURL_actualConsumption()
        );
        producerRepository.save(producer);
        return ResponseEntity.ok(ProducerToDTO.fromDomain(producer));
    }

    public ResponseEntity<?> deleteProducer(Long producerId){
        Optional<ProducerConfig> maybeConfig = producerRepository.findById(producerId);
        if ( maybeConfig.isEmpty() )
            return ResponseEntity.notFound().build();

        ProducerConfig producer = producerRepository.findById(producerId).orElseThrow();
        if(producer.getConfigurations().isEmpty()){
            producerRepository.deleteById(producerId);
            return ResponseEntity.ok(ProducerToDTO.fromDomain(producer));
        }
        return ResponseEntity.badRequest().build();
    }
}