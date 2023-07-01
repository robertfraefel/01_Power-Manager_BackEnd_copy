package powerManager.WebRestController.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
