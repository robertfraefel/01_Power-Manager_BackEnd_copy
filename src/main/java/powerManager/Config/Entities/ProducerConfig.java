package powerManager.Config.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
/**
 *<h1>ProducerConfig entity</h1>
 * The ProducerConfig entity:
 * <br>
 * <pre>
 * - ID
 * - name
 * - URL_actualPower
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
@Table(name = "Producers")
public class ProducerConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @JsonIgnore
    @ManyToMany(mappedBy = "producerList",fetch = FetchType.EAGER)
    private Set<Config> configurations = new HashSet<>();

    private String name;
    private String URL_actualPower;
    private String URL_actualConsumption;

    public ProducerConfig(Long id,
                          String name,
                          String URL_actualPower,
                          String URL_actualConsumption) {
        this.id = id;
        this.name = name;
        this.URL_actualPower = URL_actualPower;
        this.URL_actualConsumption = URL_actualConsumption;
    }
}
