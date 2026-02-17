package powerManager.Config.DTO;

import lombok.*;
/**
 *<h1>ConsumerDTO</h1>
 * ConsumerDTO class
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

public class ConsumerDTO {
    private Long id;
    private String name;
    private Integer priority;
    private Integer expectedConsumption;
    private Integer minRunTime;
    private String URL_powerOnCmd;
    private String URL_powerOffCmd;
    private String URL_actualConsumption;
    private Integer mode;
}
