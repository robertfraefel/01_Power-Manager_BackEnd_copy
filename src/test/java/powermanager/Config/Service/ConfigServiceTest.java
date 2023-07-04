package powermanager.Config.Service;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import powerManager.Config.Entities.Config;

import powerManager.Config.Repositories.ConfigRepository;
import powerManager.Config.Service.ConfigService;
import powerManager.Main;

import static org.junit.jupiter.api.Assertions.*;

/**
 *<h1>ConfigServiceTest</h1>
 * Test sequence for config service
 * <br>
 * <br>
 * <b>NOTE: Change application properties to H2 database!</b>
 * <pre>
 *  </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
@SpringBootTest(classes = Main.class)
class ConfigServiceTest {

    private final ConfigService configService;
    private Config config;
    private final Long configID = 1L;


    @Autowired
    private ConfigRepository configRepository;

    @Autowired
    public ConfigServiceTest(ConfigService configService) {
        this.configService = configService;
    }

    @BeforeEach
    void setUp() {
      config = new Config(configID,"TestConfig");
    }

    @Test
    void addConfig() {
        assertEquals(configService.addConfig(config), ResponseEntity.ok(config));
    }
    @Test
    void deleteConfig(){
        configService.addConfig(config);
        assertEquals(configService.deleteConfig(configID), new ResponseEntity<>(HttpStatus.OK));
    }
}