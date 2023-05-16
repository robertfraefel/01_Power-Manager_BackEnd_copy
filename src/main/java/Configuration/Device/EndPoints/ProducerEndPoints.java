package Configuration.Device.EndPoints;

import lombok.*;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class ProducerEndPoints {
    private String URL_actualPower;
    private String URL_actualConsumption;
}
