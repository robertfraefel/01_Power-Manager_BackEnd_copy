package powerManager.Controller.StateMachine.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
/**
 *<h1>SM_HouseConsumption</h1>
 * SM_HouseConsumption class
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
public class SM_HouseConsumption {
    private Long id;
    private String name;
    private String URL_totalConsumption;
    private Integer totalConsumption;
}
