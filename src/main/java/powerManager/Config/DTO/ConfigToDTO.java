package powerManager.Config.DTO;

import powerManager.Config.Entities.Config;

public class ConfigToDTO {
    public static ConfigDTO fromDomain(Config config){
        return new ConfigDTO(
                config.getId(),
                config.getName()
        );
    }
}
