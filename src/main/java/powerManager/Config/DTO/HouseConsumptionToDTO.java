package powerManager.Config.DTO;

import powerManager.Config.Entities.HouseConsumptionConfig;

public class HouseConsumptionToDTO {
    public static HouseConsumptionDTO fromDomain (HouseConsumptionConfig houseConsumption){
        return new HouseConsumptionDTO(
                houseConsumption.getId(),
                houseConsumption.getName(),
                houseConsumption.getURL_totalConsumption()
        );
    }
}
