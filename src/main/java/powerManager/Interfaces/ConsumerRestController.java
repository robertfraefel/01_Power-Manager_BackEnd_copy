package powerManager.Interfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.DTO.ConsumerDTO;
import powerManager.Service.ConsumerService;

@Component
@RestController
@RequestMapping("/api/v1/consumer")
public class ConsumerRestController {
    @Autowired
    private final ConsumerService consumerService;

    public ConsumerRestController(ConsumerService consumerService) {
        this.consumerService = consumerService;
    }
    @PostMapping("")
    public String addConsumer(@RequestBody ConsumerDTO newConsumer){
        return consumerService.addConsumerDTO(newConsumer);
    }



}
