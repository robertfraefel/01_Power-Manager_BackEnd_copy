package powerManager.Config.DTO;

import lombok.*;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString

public class ProducerDTO {
    private Long id;
    private String name;
    private String URL_actualPower;
    private String URL_actualConsumption;
}
