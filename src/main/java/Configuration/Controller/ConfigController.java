package Configuration.Controller;

import Configuration.Device.Consumer;
import Configuration.Device.Producer;
import Configuration.Device.Request.DeviceRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api")
public class ConfigController {

    ArrayList<Consumer> consumerList = new ArrayList<>();
    ArrayList<Producer> producerList = new ArrayList<>();

    DeviceRequest deviceRequest = new DeviceRequest(consumerList,producerList);

    @PostMapping("/config")
    public ResponseEntity<Void> createConfig(@RequestBody DeviceRequest deviceRequest) {
        if (deviceRequest.getProducer()!=null) {
            producerList.addAll(deviceRequest.getProducer());
        }
        if (deviceRequest.getConsumer()!=null) {
            consumerList.addAll(deviceRequest.getConsumer());
        }
        return ResponseEntity.ok().build();

    }
    @GetMapping("/config")
    public DeviceRequest getConfig() {
        return deviceRequest;

    }
    @GetMapping("/config/producer")
    public List<Producer> getConfigProducer() {
        return deviceRequest.getProducer();

    }
    @GetMapping("/config/consumer")
    public List<Consumer> getConfigCondumer() {
        return deviceRequest.getConsumer();

    }
}