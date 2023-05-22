package powerManager.Interfaces;

import powerManager.DTO.ConfigDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.Service.ConfigService;


@Component
@RestController
@RequestMapping("/api/v1/config")
public class ConfigRestController {
    @Autowired
    private final ConfigService configService;

    public ConfigRestController(ConfigService configService) {
        this.configService = configService;
    }
    @PostMapping("")
    public String addConfig(@RequestBody ConfigDTO newConfig){
        return configService.addConfigDTO(newConfig);
    }
    @PostMapping("/consumer/{configId}/{consumerId}")
    public void addConsumer(@PathVariable Long configId, @PathVariable Long consumerId){
        configService.addConsumer(configId,consumerId);
    }
    @PostMapping("/producer/{configId}/{producerId}")
    public void addProducer(@PathVariable Long configId, @PathVariable Long producerId){
        configService.addProducer(configId,producerId);
    }
}