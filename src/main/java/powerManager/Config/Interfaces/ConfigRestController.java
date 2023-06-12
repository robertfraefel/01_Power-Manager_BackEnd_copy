package powerManager.Config.Interfaces;

import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import powerManager.Config.DTO.ConfigDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.Config.Service.ConfigService;

import java.util.List;
import java.util.Optional;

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
    public ResponseEntity<?> addConfig(@RequestBody ConfigDTO newConfig) {
        return configService.addConfigDTO(newConfig);
    }

    @GetMapping("")
    public ResponseEntity<List<ConfigDTO>> getAllConfigs() {
        return configService.getAllConfigDTO();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConfigDTO> getConfig(@PathVariable Long id) {
        return configService.getConfigDTO(id);
    }

    @PostMapping("/consumer/{configId}/{consumerId}")
    public ResponseEntity<?> addConsumer(@PathVariable Long configId, @PathVariable Long consumerId) {
        return configService.addConsumer(configId, consumerId);
    }

    @PostMapping("/producer/{configId}/{producerId}")
    public ResponseEntity<?> addProducer(@PathVariable Long configId, @PathVariable Long producerId) {
       return configService.addProducer(configId, producerId);
    }

    @PostMapping("/houseConsumption/{configId}/{houseConsumptionId}")
    public ResponseEntity<?> addHouseConsumption(@PathVariable Long configId, @PathVariable Long houseConsumptionId) {
        return configService.addHouseConsumption(configId, houseConsumptionId);
    }

    @DeleteMapping("/consumer/{configId}/{consumerId}")
    public ResponseEntity<?>  deleteConsumer(@PathVariable Long configId, @PathVariable Long consumerId) {
        return configService.deleteConsumer(configId, consumerId);
    }

    @DeleteMapping("/producer/{configId}/{producerId}")
    public ResponseEntity<?> deleteProducer(@PathVariable Long configId, @PathVariable Long producerId) {
        return configService.deleteProducer(configId, producerId);
    }

    @DeleteMapping("/houseConsumption/{configId}/{houseConsumptionId}")
    public ResponseEntity<?> deleteHouseConsumption(@PathVariable Long configId, @PathVariable Long houseConsumptionId) {
        return configService.deleteHouseConsumption(configId, houseConsumptionId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateConfig(@PathVariable long id, @RequestBody ConfigDTO config) {
        return configService.updateConfig(id, config);
    }
}