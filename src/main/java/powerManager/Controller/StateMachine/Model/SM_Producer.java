package powerManager.Controller.StateMachine.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
/**
 *<h1>SM_Producer</h1>
 * SM_Producer class
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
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
