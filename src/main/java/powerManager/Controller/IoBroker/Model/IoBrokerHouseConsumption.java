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
public class IoBrokerHouseConsumption {
    private String name;
    private Integer totalConsumption;
}
