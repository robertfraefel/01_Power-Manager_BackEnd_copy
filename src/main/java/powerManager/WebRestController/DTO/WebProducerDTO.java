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
public class WebProducerDTO {

    private Long id;
    private String name;
    private Integer actualPower;
    private String status;
}

