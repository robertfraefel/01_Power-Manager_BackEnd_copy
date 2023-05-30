package powerManager.WebRestController.Controller;

import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.IoBroker.Model.Producer;
import powerManager.IoBroker.Schedule.Scheduler;
import powerManager.IoBroker.Model.Consumer;

import java.util.List;

@Component
@RestController
@RequestMapping("/api/v1/web")
public class DeviceRestController {

    private final Scheduler scheduler;

    public DeviceRestController(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    @GetMapping("/consumer")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<Consumer> getConsumers(){
        return scheduler.getConsumers();
    }

    @GetMapping("/producer")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<Producer> getProducers(){
        return scheduler.getProducers();
    }
}
