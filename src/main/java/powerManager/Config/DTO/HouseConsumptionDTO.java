package powerManager.Config.DTO;

import lombok.*;
/**
 *<h1>HouseConsumptionDTO</h1>
 * HouseConsumptionDTO class
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString

public class HouseConsumptionDTO {
    private Long id;
    private String name;
    private String URL_totalConsumption;
}