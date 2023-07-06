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

import java.util.*;

/**
 *<h1>Producer Service </h1>
 * Handles the the Producer devices. Producer devices can be added updated and deleted
 * <br>
 * <br>
 * <b>NOTE: Producer devices will be stored at the database</b>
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
public class ProducerService {
    private ProducerRepository producerRepository;

    @Autowired
    public ProducerService(ProducerRepository producerRepository) {
        this.producerRepository = producerRepository;
    }

    public ResponseEntity<?> addProducer(ProducerConfig producer){
        Map<String, String> data = new HashMap<>();
        boolean producerExists = producerRepository.findById(producer.getId()).isPresent();
        if(producerExists){
            data.put("message", "Producer ID already exists");
            return new ResponseEntity<>(data,HttpStatus.BAD_REQUEST);
        }
        producerRepository.save(producer);
        return ResponseEntity.ok(producer);
    }

    public ResponseEntity<?>  addProducerDTO (ProducerDTO producerDTO) {
        return addProducer(new ProducerConfig(
                producerDTO.getId(),
                producerDTO.getName(),
                producerDTO.getURL_actualPower(),
                producerDTO.getURL_actualConsumption()
                )
        );
    }

    public ResponseEntity<ProducerDTO> getProducerDTO(Long producerId){
        ProducerConfig producer = producerRepository.findById(producerId)
                .orElseThrow(()-> new ProducerNotFoundException("Get not successful: producer with id =" + producerId + " not found"));
        return ResponseEntity.ok(ProducerToDTO.fromDomain(producer));
    }

    public ResponseEntity<List<ProducerDTO>> getAllProducerWithConfigId(Long configId){
        List<ProducerConfig> allProducer = producerRepository.findProducersByConfigurationsId(configId);
        List<ProducerDTO> allProducerDTO = new ArrayList<>();
        for( ProducerConfig producer : allProducer){
            allProducerDTO.add(ProducerToDTO.fromDomain(producer));
        }
        return ResponseEntity.ok(allProducerDTO);
    }

    public ResponseEntity<List<ProducerDTO>> getAllProducerDTO(){
        List<ProducerConfig> allProducer  = producerRepository.findAll();
        List<ProducerDTO> allProducerDTO = new ArrayList<>();
        for( ProducerConfig producer : allProducer){
            allProducerDTO.add(ProducerToDTO.fromDomain(producer));
        }
        return ResponseEntity.ok(allProducerDTO);
    }

    public ResponseEntity<?> updateProducer(Long producerId, ProducerDTO producerDTO){
        Map<String, String> data = new HashMap<>();
        if(producerDTO.getId() != null && !producerDTO.getId().equals(producerId)){
            data.put("message", "Path variable of id is not equal to producer id");
            return new ResponseEntity<>(data,HttpStatus.CONFLICT);
        }

        Optional<ProducerConfig> maybeConfig = producerRepository.findById(producerId);
        if ( maybeConfig.isEmpty() ) {
            data.put("message", "Unable to update producer with given id " + producerId);
            return new ResponseEntity<>(data,HttpStatus.NOT_FOUND);
        }
        ProducerConfig producer = producerRepository.findById(producerId).orElseThrow();

        producer.setId(producerDTO.getId());
        producer.setName(producerDTO.getName());
        producer.setURL_actualPower(producerDTO.getURL_actualPower());
        producer.setURL_actualConsumption(producer.getURL_actualConsumption());

        producerRepository.save(producer);
        return ResponseEntity.ok(ProducerToDTO.fromDomain(producer));
    }

    public ResponseEntity<?> deleteProducer(Long producerId){
        Map<String, String> data = new HashMap<>();
        Optional<ProducerConfig> maybeConfig = producerRepository.findById(producerId);
        if ( maybeConfig.isEmpty() ) {
            data.put("message", "Unable to delete producer with given id " + producerId);
            return new ResponseEntity<>(data,HttpStatus.NOT_FOUND);
        }
        ProducerConfig producer = producerRepository.findById(producerId).orElseThrow();
        if(producer.getConfigurations().isEmpty()){
            producerRepository.deleteById(producerId);
            return ResponseEntity.ok(ProducerToDTO.fromDomain(producer));
        }
        return ResponseEntity.badRequest().build();
    }
}