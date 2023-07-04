package powerManager.Config.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
/**
 *<h1>HouseConsumptionConfig entity</h1>
 * The HouseConsumptionConfig entity:
 * <br>
 * <pre>
 * - ID
 * - name
 * - URL_totalConsumption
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
@Table(name = "HouseConsumption")
public class HouseConsumptionConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @JsonIgnore
    @ManyToMany(mappedBy = "houseConsumptionList",fetch = FetchType.EAGER)
    private Set<Config> configurations = new HashSet<>();

    private String name;
    private String URL_totalConsumption;

    public HouseConsumptionConfig(Long id,
                                  String name,
                                  String URL_totalConsumption) {
        this.id = id;
        this.name = name;
        this.URL_totalConsumption = URL_totalConsumption;
    }
}
