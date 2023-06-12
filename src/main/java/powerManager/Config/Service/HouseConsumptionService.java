package powerManager.Config.Service;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import powerManager.Config.DTO.HouseConsumptionDTO;
import powerManager.Config.DTO.HouseConsumptionToDTO;
import powerManager.Config.Entities.HouseConsumptionConfig;
import powerManager.Config.Exception.HouseConsumptionNotFoundException;
import powerManager.Config.Repositories.HouseConsumptionRepository;

import java.util.ArrayList;
import java.util.List;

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
    public String addHouseConsumption(HouseConsumptionConfig houseConsumption){

        boolean houseConsumptionExists = houseConsumptionRepository.findById(houseConsumption.getId()).isPresent();
        if(houseConsumptionExists){
            throw new HouseConsumptionNotFoundException("HouseConsumption ID already exists");
        }

        houseConsumptionRepository.save(houseConsumption);
        return "HouseConsumption added";
    }

    public String addHouseConsumptionDTO (HouseConsumptionDTO houseConsumptionDTO) {
        return addHouseConsumption(new HouseConsumptionConfig(
                houseConsumptionDTO.getId(),
                houseConsumptionDTO.getName(),
                houseConsumptionDTO.getURL_totalConsumption()
                )
        );
    }

    public HouseConsumptionDTO getHouseConsumptionDTO(Long houseConsumptionId){
        HouseConsumptionConfig houseConsumption = houseConsumptionRepository.findById(houseConsumptionId)
                .orElseThrow(()-> new HouseConsumptionNotFoundException("Get not succesfull: HouseConsumption with id =" + houseConsumptionId + " not found"));
        return HouseConsumptionToDTO.fromDomain(houseConsumption);
    }

    public List<HouseConsumptionDTO> getAllHouseConsumptionWithConfigId(Long configId){
        List<HouseConsumptionConfig> allHouseConsumption = houseConsumptionRepository.findHouseConsumptionByConfigurationsId(configId);
        List<HouseConsumptionDTO> allHouseConsumptionDTO = new ArrayList<>();
        for( HouseConsumptionConfig houseConsumption : allHouseConsumption){
            allHouseConsumptionDTO.add(HouseConsumptionToDTO.fromDomain(houseConsumption));
        }
        return allHouseConsumptionDTO;
    }
    public List<HouseConsumptionDTO> getAllHouseConsumptionDTO(){
        List<HouseConsumptionConfig> allHouseConsumption  = houseConsumptionRepository.findAll();
        List<HouseConsumptionDTO> allHouseConsumptionDTO = new ArrayList<>();
        for( HouseConsumptionConfig houseConsumption : allHouseConsumption){
            allHouseConsumptionDTO.add(HouseConsumptionToDTO.fromDomain(houseConsumption));
        }
        return allHouseConsumptionDTO;
    }
}
