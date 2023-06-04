package powerManager.WebRestController.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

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
    public void setConfig(@PathVariable Long id){
        stateMachine.setConfigId(id);
    }
    @GetMapping("/status")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String getControllerStatus(){
        return stateMachine.getActual_State().toString();
    }



}
