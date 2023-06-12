package powerManager.Config.Interfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.Config.DTO.HouseConsumptionDTO;
import powerManager.Config.Service.HouseConsumptionService;

import java.util.List;

@Component
@RestController
@RequestMapping("/api/v1/config/houseConsumption")
public class HouseConsumptionRestController {

    private final HouseConsumptionService houseConsumptionService;

    @Autowired
    public HouseConsumptionRestController(HouseConsumptionService houseConsumptionService) {
        this.houseConsumptionService = houseConsumptionService;
    }
    @PostMapping("")
    public String addHouseConsumption(@RequestBody HouseConsumptionDTO newHouseConsumption){
        return houseConsumptionService.addHouseConsumptionDTO(newHouseConsumption);
    }

    @GetMapping("")
    public List<HouseConsumptionDTO> getAllHouseConsumption(){
        return houseConsumptionService.getAllHouseConsumptionDTO();
    }

    @GetMapping("{houseConsumptionId}")
    public HouseConsumptionDTO getHouseConsumption(@PathVariable Long houseConsumptionId){
        return houseConsumptionService.getHouseConsumptionDTO(houseConsumptionId);
    }

    @GetMapping("config/{configId}")
    public List<HouseConsumptionDTO> getAllHouseConsumptionWithConfigId(@PathVariable Long configId){
        return houseConsumptionService.getAllHouseConsumptionWithConfigId((configId));
    }
}
