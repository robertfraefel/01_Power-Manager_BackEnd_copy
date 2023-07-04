package powerManager.Config.DTO;

import powerManager.Config.Entities.HouseConsumptionConfig;
/**
 *<h1>HouseConsumptionToDTO</h1>
 *  Convert HouseConsumptionDTO object to HouseConsumption object
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
public class HouseConsumptionToDTO {
    public static HouseConsumptionDTO fromDomain (HouseConsumptionConfig houseConsumption){
        return new HouseConsumptionDTO(
                houseConsumption.getId(),
                houseConsumption.getName(),
                houseConsumption.getURL_totalConsumption()
        );
    }
}
