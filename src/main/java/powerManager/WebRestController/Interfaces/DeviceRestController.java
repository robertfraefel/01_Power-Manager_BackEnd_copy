package powerManager.WebRestController.Interfaces;

import io.swagger.v3.oas.annotations.Parameter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import powerManager.Controller.StateMachine.Model.SM_Consumer;
import powerManager.Controller.StateMachine.Model.SM_Producer;
import powerManager.Controller.StateMachine.StateMachine;

import java.util.List;

@Component
@RestController
@RequestMapping("/api/v1/web")
public class DeviceRestController {

    private final StateMachine stateMachine;

    @Autowired
    public DeviceRestController(StateMachine stateMachine) {
        this.stateMachine = stateMachine;
    }

    @GetMapping("/consumer")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<SM_Consumer> getConsumers(){return stateMachine.getConsumerList();
    }

    @GetMapping("/producer")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<SM_Producer> getProducers(){
        return stateMachine.getProducerList();
    }

    @PostMapping("/Config/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ResponseEntity<String>  setConfig(@PathVariable Long id){
        return stateMachine.setConfigId(id);
    }
    @PostMapping("/Command/{command}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Parameter(description = "Set boolean 'true' to start controller. Set boolean 'false' to stop controller")
    public ResponseEntity<String> setConfig(@PathVariable boolean command){
        return stateMachine.setCommandRun(command);
    }

    @GetMapping("/status")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String getControllerStatus(){
        return stateMachine.getActual_State().toString();
    }



}
