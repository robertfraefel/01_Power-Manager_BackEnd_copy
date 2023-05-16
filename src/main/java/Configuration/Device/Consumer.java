package Configuration.Device;

import Configuration.Device.EndPoints.ConsumerEndPoints;
import lombok.*;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Consumer {
    private String name;
    private Integer id;
    private ConsumerEndPoints endPoints;
    private Integer priority;
    private Integer expectedConsumption;
    private Integer minRunTime;
    private Boolean powerOnCmd;
    private Boolean powerOffCmd;
    private long actualConsumption;
}
