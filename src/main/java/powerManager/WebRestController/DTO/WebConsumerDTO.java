package powerManager.WebRestController.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
/**
 *<h1>WebConsumerDTO</h1>
 * WebConsumerDTO class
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
public class WebConsumerDTO {

    private Long id;
    private String name;
    private Integer actualConsumption;
    private String status;
    private Long remainingOnTime;
    private Integer mode; // 0 -> auto , 1 -> permanent On , 2 --> permanent off, 3 --> ignore consumer
}
