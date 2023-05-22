package powerManager.Interfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.DTO.ProducerDTO;
import powerManager.Service.ProducerService;

@Component
@RestController
@RequestMapping("/api/v1/producer")
public class ProducerRestController {
    @Autowired
    private final ProducerService producerService;

    public ProducerRestController(ProducerService producerService) {
        this.producerService = producerService;
    }
    @PostMapping("")
    public String addProducer(@RequestBody ProducerDTO newProducer){
        return producerService.addProducerDTO(newProducer);
    }




}