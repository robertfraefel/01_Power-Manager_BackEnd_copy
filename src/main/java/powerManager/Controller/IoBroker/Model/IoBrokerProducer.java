package powerManager.Controller.IoBroker.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//LOMBOK
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IoBrokerProducer {
    private String name;
    private Integer actualPower;
}
