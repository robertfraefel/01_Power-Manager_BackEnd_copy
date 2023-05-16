package Configuration.Device.EndPoints;

import lombok.*;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class ConsumerEndPoints {
    private String URL_powerOnCmd;
    private String URL_powerOffCmd;
    private String URL_actualConsumption;

}
