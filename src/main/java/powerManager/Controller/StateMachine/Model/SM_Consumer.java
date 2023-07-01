package powerManager.Controller.StateMachine.Model;

import lombok.*;


//LOMBOK
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class SM_Consumer implements Comparable<SM_Consumer> {

    private Long id;
    private String name;
    private Integer priority;
    private Integer expectedConsumption;
    private Integer minRunTime;
    private String URL_powerOnCmd;
    private String URL_powerOffCmd;
    private String URL_actualConsumption;
    private Integer actualConsumption;
    private String status;
    private Long switchOnTime;
    private Long remainingOnTime;
    private Integer mode; // 0 -> auto , 1 -> permanent On , 2 --> permanent off, 3 --> ignore consumer
    private String lastCommand;

    @Override
    public int compareTo(SM_Consumer consumer) {
        return this.priority.compareTo(consumer.getPriority());
    }
}
