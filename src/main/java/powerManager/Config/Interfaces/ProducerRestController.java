package powerManager.Config.Interfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.Config.DTO.ConsumerDTO;
import powerManager.Config.DTO.ProducerDTO;
import powerManager.Config.Service.ProducerService;

import java.util.List;

@Component
@RestController
@RequestMapping("/api/v1/config/producer")
public class ProducerRestController {

    private final ProducerService producerService;

    @Autowired
    public ProducerRestController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("")
    public String addProducer(@RequestBody ProducerDTO newProducer){
        return producerService.addProducerDTO(newProducer);
    }

    @GetMapping("")
    public List<ProducerDTO> getAllProducer(){
        return producerService.getAllProducerDTO();
    }
    @GetMapping("{producerId}")
    public ProducerDTO getProducer(@PathVariable Long producerId){
        return producerService.getProducerDTO(producerId);
    }

    @GetMapping("config/{configId}")
    public List<ProducerDTO> getAllProducerWithConfigId(@PathVariable Long configId){
        return producerService.getAllProducerWithConfigId((configId));
    }
}