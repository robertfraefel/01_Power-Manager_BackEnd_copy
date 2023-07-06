package powerManager.Config.Service;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import powerManager.Config.DTO.*;
import powerManager.Config.Entities.HouseConsumptionConfig;
import powerManager.Config.Exception.HouseConsumptionNotFoundException;
import powerManager.Config.Repositories.HouseConsumptionRepository;

import java.util.*;

/**
 *<h1>HouseConsumption Service </h1>
 * Handles the the house consumption devices. House consumption devices can be added updated and deleted
 * <br>
 * <br>
 * <b>NOTE: HouseConsumption devices will be stored at the database</b>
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
public class HouseConsumptionService {
    private HouseConsumptionRepository houseConsumptionRepository;

    @Autowired
    public HouseConsumptionService(HouseConsumptionRepository houseConsumptionRepository) {
        this.houseConsumptionRepository = houseConsumptionRepository;
    }
    public ResponseEntity<?> addHouseConsumption(HouseConsumptionConfig houseConsumption){
        Map<String, String> data = new HashMap<>();

        boolean houseConsumptionExists = houseConsumptionRepository.findById(houseConsumption.getId()).isPresent();
        if(houseConsumptionExists){
            data.put("message", "Consumer ID already exists");
            return new ResponseEntity<>(data,HttpStatus.BAD_REQUEST);
        }

        houseConsumptionRepository.save(houseConsumption);
        return ResponseEntity.ok(houseConsumption);
    }

    public ResponseEntity<?> addHouseConsumptionDTO (HouseConsumptionDTO houseConsumptionDTO) {
        return addHouseConsumption(new HouseConsumptionConfig(
                houseConsumptionDTO.getId(),
                houseConsumptionDTO.getName(),
                houseConsumptionDTO.getURL_totalConsumption()
                )
        );
    }

    public ResponseEntity<HouseConsumptionDTO> getHouseConsumptionDTO(Long houseConsumptionId){
        HouseConsumptionConfig houseConsumption = houseConsumptionRepository.findById(houseConsumptionId)
                .orElseThrow(()-> new HouseConsumptionNotFoundException("Get not succesfull: HouseConsumption with id =" + houseConsumptionId + " not found"));
        return ResponseEntity.ok(HouseConsumptionToDTO.fromDomain(houseConsumption));
    }

    public ResponseEntity<List<HouseConsumptionDTO>> getAllHouseConsumptionWithConfigId(Long configId){
        List<HouseConsumptionConfig> allHouseConsumption = houseConsumptionRepository.findHouseConsumptionByConfigurationsId(configId);
        List<HouseConsumptionDTO> allHouseConsumptionDTO = new ArrayList<>();
        for( HouseConsumptionConfig houseConsumption : allHouseConsumption){
            allHouseConsumptionDTO.add(HouseConsumptionToDTO.fromDomain(houseConsumption));
        }
        return ResponseEntity.ok(allHouseConsumptionDTO);
    }

    public ResponseEntity<List<HouseConsumptionDTO>> getAllHouseConsumptionDTO(){
        List<HouseConsumptionConfig> allHouseConsumption  = houseConsumptionRepository.findAll();
        List<HouseConsumptionDTO> allHouseConsumptionDTO = new ArrayList<>();
        for( HouseConsumptionConfig houseConsumption : allHouseConsumption){
            allHouseConsumptionDTO.add(HouseConsumptionToDTO.fromDomain(houseConsumption));
        }
        return ResponseEntity.ok(allHouseConsumptionDTO);
    }

    public ResponseEntity<?> updateHouseConsumption(Long houseConsumptionId, HouseConsumptionDTO houseConsumptionDTO){
        if(houseConsumptionDTO.getId() != null && !houseConsumptionDTO.getId().equals(houseConsumptionId))
            return new ResponseEntity<>( "Path variable of id is not equal to consumer id", HttpStatus.CONFLICT );

        Optional<HouseConsumptionConfig> maybeConfig = houseConsumptionRepository.findById(houseConsumptionId);
        if ( maybeConfig.isEmpty() )
            return new ResponseEntity<>( "Unable to update consumer with given id " + houseConsumptionId,HttpStatus.NOT_FOUND );

        HouseConsumptionConfig houseConsumption = houseConsumptionRepository.findById(houseConsumptionId).orElseThrow();

        houseConsumption.setId(houseConsumptionDTO.getId());
        houseConsumption.setName(houseConsumptionDTO.getName());
        houseConsumption.setURL_totalConsumption(houseConsumptionDTO.getURL_totalConsumption());

        houseConsumptionRepository.save(houseConsumption);
        return ResponseEntity.ok(HouseConsumptionToDTO.fromDomain(houseConsumption));
    }

    public ResponseEntity<?> deleteHouseConsumption(Long houseConsumptionId){
        Optional<HouseConsumptionConfig> maybeConfig = houseConsumptionRepository.findById(houseConsumptionId);
        if ( maybeConfig.isEmpty() )
            return ResponseEntity.notFound().build();

        HouseConsumptionConfig houseConsumption = houseConsumptionRepository.findById(houseConsumptionId).orElseThrow();
        if(houseConsumption.getConfigurations().isEmpty()){
            houseConsumptionRepository.deleteById(houseConsumptionId);
            return ResponseEntity.ok(HouseConsumptionToDTO.fromDomain(houseConsumption));
        }
        return ResponseEntity.badRequest().build();
    }
}
