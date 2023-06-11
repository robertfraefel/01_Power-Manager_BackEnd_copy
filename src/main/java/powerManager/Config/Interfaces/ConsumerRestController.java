package powerManager.Config.Interfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.Config.DTO.ConsumerDTO;
import powerManager.Config.Service.ConsumerService;

import java.util.List;

@Component
@RestController
@RequestMapping("/api/v1/config/consumer")
public class ConsumerRestController {

    private final ConsumerService consumerService;

    @Autowired
    public ConsumerRestController(ConsumerService consumerService) {
        this.consumerService = consumerService;
    }

    @PostMapping("")
    public String addConsumer(@RequestBody ConsumerDTO newConsumer){
        return consumerService.addConsumerDTO(newConsumer);
    }
    @GetMapping("")
    public List<ConsumerDTO> getAllConsumer(){
        return consumerService.getAllConsumerDTO();
    }
    @GetMapping("/{consumerId}")
    public ConsumerDTO getConsumer(@PathVariable Long consumerId){
        return consumerService.getConsumerDTO(consumerId);
    }

    @GetMapping("/config/{configId}")
    public List<ConsumerDTO> getAllConsumerWithConfigId(@PathVariable Long configId){
        return consumerService.getAllConsumerWithConfigId(configId);
    }
}
