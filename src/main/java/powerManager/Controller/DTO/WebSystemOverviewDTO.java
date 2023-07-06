package powerManager.Controller.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
/**
 *<h1>WebSystemOverviewDTO</h1>
 * WebSystemOverviewDTO class
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   06.07.2023
 */
//LOMBOK
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WebSystemOverviewDTO {
    private String configuration;
    private Integer totalPower;
    private Integer totalConsumption;
    private Integer remainingPower;
    private String lastPowerONCommandLog;
    private String lastPowerOFFCommandLog;
}
