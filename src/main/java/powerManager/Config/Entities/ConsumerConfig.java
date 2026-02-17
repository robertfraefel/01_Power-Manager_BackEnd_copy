package powerManager.Config.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;
/**
 *<h1>ConsumerConfig entity</h1>
 * The ConsumerConfig entity:
 * <br>
 * <pre>
 * - ID
 * - name
 * - priority
 * - expectedConsumption
 * - minRunTime
 * - URL_powerOnCmd
 * - URL_powerOffCmd
 * - URL_actualConsumption
 *</pre>
 * <br>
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

@Entity
@Table(name = "Consumers")
public class ConsumerConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @JsonIgnore
    @ManyToMany(mappedBy = "consumerList",fetch = FetchType.EAGER)

    private Set<Config> configurations = new HashSet<>();

    private String name;
    private Integer priority;
    private Integer expectedConsumption;
    private Integer minRunTime;
    private String URL_powerOnCmd;
    private String URL_powerOffCmd;
    private String URL_actualConsumption;
    private Integer mode = 0;

    public ConsumerConfig(Long id,
                          String name,
                          Integer priority,
                          Integer expectedConsumption,
                          Integer minRunTime,
                          String URL_powerOnCmd,
                          String URL_powerOffCmd,
                          String URL_actualConsumption,
                          Integer mode) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.expectedConsumption = expectedConsumption;
        this.minRunTime = minRunTime;
        this.URL_powerOnCmd = URL_powerOnCmd;
        this.URL_powerOffCmd = URL_powerOffCmd;
        this.URL_actualConsumption = URL_actualConsumption;
        this.mode = mode;
    }
}
