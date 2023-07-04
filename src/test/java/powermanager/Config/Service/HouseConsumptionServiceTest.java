package powermanager.Config.Service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import powerManager.Config.DTO.HouseConsumptionDTO;
import powerManager.Config.Entities.HouseConsumptionConfig;
import powerManager.Config.Repositories.HouseConsumptionRepository;
import powerManager.Config.Service.HouseConsumptionService;
import powerManager.Main;
import static org.junit.jupiter.api.Assertions.*;

/**
 *<h1>HouseConsumptionServiceTest</h1>
 * Test sequence for house consumption service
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
class HouseConsumptionServiceTest {
    private final HouseConsumptionService houseConsumptionService;
    HouseConsumptionDTO houseConsumptionDTO;
    HouseConsumptionDTO updatedHouseConsumptionDTO;
    HouseConsumptionConfig houseConsumption;


    @Autowired
    private HouseConsumptionRepository houseConsumptionRepository;

    @Autowired
    public HouseConsumptionServiceTest(HouseConsumptionService houseConsumptionService) {
        this.houseConsumptionService = houseConsumptionService;
    }
    @BeforeEach
    void setUp() {
        houseConsumption = new HouseConsumptionConfig(
                1L,
                "TestHouseConsumption",
                "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=1"
        );
        houseConsumptionDTO = new HouseConsumptionDTO(
                1L,
                "TestHouseConsumption",
                "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=1"
        );
        updatedHouseConsumptionDTO = new HouseConsumptionDTO(
                1L,
                "TestHouseConsumption_update",
                "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=1"
        );
    }

    @Test
    void addHouseConsumption() {
        assertEquals(houseConsumptionService.addHouseConsumption(houseConsumption), ResponseEntity.ok(houseConsumption));
    }

    @Test
    void deleteHouseConsumption() {
        assertEquals(houseConsumptionService.deleteHouseConsumption(houseConsumptionDTO.getId()).getStatusCode(), HttpStatusCode.valueOf(200));
    }

}