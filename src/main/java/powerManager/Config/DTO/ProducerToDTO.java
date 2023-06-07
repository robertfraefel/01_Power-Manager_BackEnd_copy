package powerManager.Config.DTO;

import powerManager.Config.Entities.ProducerConfig;

public class
ProducerToDTO {
    public static ProducerDTO fromDomain (ProducerConfig producer){
        return new ProducerDTO(
                producer.getId(),
                producer.getName(),
                producer.getURL_actualPower(),
                producer.getURL_actualConsumption()
        );
    }
}
