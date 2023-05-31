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

public class IoBrokerConsumer {
    private String name;
    private String Status;
    private Integer actualConsumption;
}
