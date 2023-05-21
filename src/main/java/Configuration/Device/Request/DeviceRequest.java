package Configuration.Device.Request;

import Configuration.Device.Consumer;
import Configuration.Device.Producer;
import lombok.*;
import org.springframework.stereotype.Component;

import java.util.List;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString

@Component
public class DeviceRequest {
    private List<Consumer> consumer;
    private List<Producer> producer;
}
