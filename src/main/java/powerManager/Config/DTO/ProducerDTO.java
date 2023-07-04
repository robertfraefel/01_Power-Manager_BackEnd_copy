package powerManager.Config.DTO;

import lombok.*;
/**
 *<h1>ProducerDTO</h1>
 * ProducerDTO class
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

public class ProducerDTO {
    private Long id;
    private String name;
    private String URL_actualPower;
    private String URL_actualConsumption;
}
