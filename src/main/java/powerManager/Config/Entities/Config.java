package powerManager.Config.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
/**
 *<h1>Config entity</h1>
 * The config entity:
 * <br>
 * <pre>
 * - ID
 * - name
 * - ConsumerConfig (ManyToMany relation)
 * - ProducerConfig (ManyToMany relation)
 * - HouseConsumptionConfig (ManyToMany relation)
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
@Table(name = "Configurations")
public class Config {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @ManyToMany(fetch = FetchType.EAGER,
            cascade =
                    {
                            CascadeType.DETACH,
                            CascadeType.MERGE,
                            CascadeType.REFRESH,
                            CascadeType.PERSIST
                    })
    @JoinTable(name = "config_consumer",
            joinColumns = @JoinColumn(name = "configurationID"),
            inverseJoinColumns = @JoinColumn(name = "consumerID")
    )
    private Set<ConsumerConfig> consumerList = new HashSet<>();

    @ManyToMany(fetch = FetchType.EAGER,
            cascade =
                    {
                            CascadeType.DETACH,
                            CascadeType.MERGE,
                            CascadeType.REFRESH,
                            CascadeType.PERSIST
                    })
    @JoinTable(name = "config_producer",
            joinColumns = @JoinColumn(name = "configurationID"),
            inverseJoinColumns = @JoinColumn(name = "producerID")
    )
    private Set<ProducerConfig> producerList = new HashSet<>();

    @ManyToMany(fetch = FetchType.EAGER,
            cascade =
                    {
                            CascadeType.DETACH,
                            CascadeType.MERGE,
                            CascadeType.REFRESH,
                            CascadeType.PERSIST
                    })
    @JoinTable(name = "config_houseConsumption",
            joinColumns = @JoinColumn(name = "configurationID"),
            inverseJoinColumns = @JoinColumn(name = "houseConsumptionID")
    )
    private Set<HouseConsumptionConfig> houseConsumptionList = new HashSet<>();

    public Config(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    public void addConsumer(ConsumerConfig consumer){consumerList.add(consumer);}

    public void addProducer(ProducerConfig producer){producerList.add(producer);}

    public void addHouseConsumption(HouseConsumptionConfig houseConsumption){houseConsumptionList.add(houseConsumption);}

    public void deleteConsumerFromConfig(ConsumerConfig consumer){
        consumerList.removeIf(c -> c.getId().equals(consumer.getId()));}

    public void deleteProducerFromConfig(ProducerConfig producer){
        producerList.removeIf(p -> p.getId().equals(producer.getId()));}

    public void deleteHouseConsumptionFromConfig(HouseConsumptionConfig houseConsumption){
        houseConsumptionList.removeIf(h -> h.getId().equals(houseConsumption.getId()));}

    public Boolean findConsumerFromConfig(ConsumerConfig consumer){
        for(ConsumerConfig c : consumerList)
        {
            if (Objects.equals(c.getId(), consumer.getId()))
                return true;
        }
        return false;
    }

    public Boolean findProducerFromConfig(ProducerConfig producer){
        for(ProducerConfig p : producerList)
        {
            if (Objects.equals(p.getId(), producer.getId()))
                return true;
        }
        return false;
    }

    public Boolean findHouseConsumptionFromConfig(HouseConsumptionConfig houseConsumption){
        for(HouseConsumptionConfig h : houseConsumptionList)
        {
            if (Objects.equals(h.getId(), houseConsumption.getId()))
                return true;
        }
        return false;
    }

}
