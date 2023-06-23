package powerManager.Config.DTO;

import lombok.*;

//LOMBOK
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString

public class HouseConsumptionDTO {
    private Long id;
    private String name;
    private String URL_totalConsumption;
}