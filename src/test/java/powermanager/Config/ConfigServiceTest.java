package powermanager.Config;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import powerManager.Config.DTO.ConfigDTO;
import powerManager.Config.Service.ConfigService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest
public class ConfigServiceTest {
    private final ConfigService configService;

    @Autowired
    public ConfigServiceTest(ConfigService configService) {
        this.configService = configService;
    }

    @Test
    void addConfig() throws Exception{
        ConfigDTO configDto = new ConfigDTO(
                99L,
                "Summer"
        );
        configService.addConfigDTO(configDto);
        assertEquals(configService.getConfigDTO(1L).getName() , "Summer");

    }

    @Test
    void addConfigAlreadyExists() throws Exception{
        ConfigDTO configDto = new ConfigDTO(
                7L,
                "Summer"
        );
        Assertions.assertThrows(IllegalStateException.class, ()->configService.addConfigDTO(configDto));

    }

    @Test
    void getConfigDTO(){

    }
}
