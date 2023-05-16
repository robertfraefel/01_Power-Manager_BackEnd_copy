package Configuration.Device;

import Configuration.Device.EndPoints.ProducerEndPoints;
import lombok.*;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Producer {
    private String name;
    private Integer id;
    private ProducerEndPoints endPoints;
    private long actualPower;
    private long actualConsumption;
}
