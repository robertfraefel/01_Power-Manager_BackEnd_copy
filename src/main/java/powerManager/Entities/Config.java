package powerManager.Entities;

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
public class Config {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "ConsumerList",
            joinColumns = @JoinColumn(name = "configurationID"),
            inverseJoinColumns = @JoinColumn(name = "consumerID")
    )
    private Set<Consumer> consumerList = new HashSet<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "ProducerList",
            joinColumns = @JoinColumn(name = "configurationID"),
            inverseJoinColumns = @JoinColumn(name = "producerID")
    )
    private Set<Producer> producerList = new HashSet<>();

    public Config(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    public void addConsumer(Consumer consumer){consumerList.add(consumer);}
    public void addProducer(Producer producer){producerList.add(producer);}

}
