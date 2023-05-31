package powerManager.Controller.StateMachine.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//LOMBOK
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SM_Producer {

    private Long id;
    private String name;
    private String URL_actualPower;
    private String URL_actualConsumption;
    private Integer actualPower;
    private String status;
}
