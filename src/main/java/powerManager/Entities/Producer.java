package powerManager.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

@Entity
public class Producer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToMany(mappedBy = "producerList",fetch = FetchType.EAGER)
    private Set<Config> configurations = new HashSet<>();

    private String name;
    private String URL_actualPower;
    private String URL_actualConsumption;

    public Producer(Long id, String name, String URL_actualPower, String URL_actualConsumption) {
        this.id = id;
        this.name = name;
        this.URL_actualPower = URL_actualPower;
        this.URL_actualConsumption = URL_actualConsumption;
    }
}
