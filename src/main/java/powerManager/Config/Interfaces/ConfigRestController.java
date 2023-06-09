package powerManager.Config.Interfaces;

import powerManager.Config.DTO.ConfigDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.Config.Service.ConfigService;

import java.util.List;

@Component
@RestController
@RequestMapping("/api/v1/config")
public class ConfigRestController {

    private final ConfigService configService;

    @Autowired
    public ConfigRestController(ConfigService configService) {
        this.configService = configService;
    }

    @PostMapping("")
    public String addConfig(@RequestBody ConfigDTO newConfig){
        return configService.addConfigDTO(newConfig);
    }

    @GetMapping("")
    public List<ConfigDTO> getAllConfigs(){
        return configService.getAllConfigDTO();
    }

    @GetMapping("/{id}")
    public ConfigDTO getConfig(@PathVariable Long id){
        return configService.getConfigDTO(id);
    }

    @PostMapping("/consumer/{configId}/{consumerId}")
    public void addConsumer(@PathVariable Long configId, @PathVariable Long consumerId){
        configService.addConsumer(configId,consumerId);
    }
    @PostMapping("/producer/{configId}/{producerId}")
    public void addProducer(@PathVariable Long configId, @PathVariable Long producerId){
        configService.addProducer(configId,producerId);
    }
    //@DeleteMapping("/{configId}/consumer/{consumerId}")
    @DeleteMapping("/consumer/{configId}/{consumerId}")
    public void deleteConsumer(@PathVariable Long configId,@PathVariable Long consumerId){
        configService.deleteConsumer(configId,consumerId);
    }
    //@DeleteMapping("/{configId}/producer/{producerId}")
    @DeleteMapping("/producer/{configId}/{producerId}")
    public void deleteProducer(@PathVariable Long configId,@PathVariable Long producerId){
        configService.deleteProducer(configId,producerId);
    }
}