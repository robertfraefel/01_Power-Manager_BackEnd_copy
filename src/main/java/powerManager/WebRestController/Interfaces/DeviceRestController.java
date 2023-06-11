package powerManager.WebRestController.Interfaces;

import io.swagger.v3.oas.annotations.Parameter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import powerManager.WebRestController.DTO.WebConsumerDTO;
import powerManager.WebRestController.DTO.WebProducerDTO;
import powerManager.WebRestController.Service.WebConsumerService;
import powerManager.WebRestController.Service.WebProducerService;
import powerManager.WebRestController.Service.WebStateMachineService;

import java.util.List;

@Component
@RestController
@RequestMapping("/api/v1/web")
public class DeviceRestController {

    private final WebConsumerService consumerService;
    private final WebProducerService producerService;
    private final WebStateMachineService stateMachineService;

    @Autowired
    public DeviceRestController(WebConsumerService consumerService, WebProducerService producerService, WebStateMachineService stateMachineService) {
        this.consumerService = consumerService;
        this.producerService = producerService;
        this.stateMachineService = stateMachineService;
    }

    @GetMapping("/consumer")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<WebConsumerDTO> getConsumers(){return consumerService.getAllConsumerDTO();
    }

    @GetMapping("/producer")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<WebProducerDTO> getProducers(){return producerService.getAllProducerDTO();}

    @PostMapping("/Config/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ResponseEntity<String>  setConfig(@PathVariable Long id){
        return stateMachineService.setConfigId(id);
    }

    @PostMapping("/Command/{command}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Parameter(description = "Set boolean 'true' to start controller. Set boolean 'false' to stop controller")
    public ResponseEntity<String> setCommand(@PathVariable boolean command){
        return stateMachineService.setCommand(command);
    }

    @GetMapping("/status")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String getControllerStatus(){
        return stateMachineService.getActualState();
    }



}
