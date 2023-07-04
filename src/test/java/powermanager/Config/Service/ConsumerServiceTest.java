package powermanager.Config.Service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import powerManager.Config.DTO.ConsumerDTO;
import powerManager.Config.Entities.ConsumerConfig;
import powerManager.Config.Repositories.ConsumerRepository;
import powerManager.Config.Service.ConsumerService;
import powerManager.Main;
import static org.junit.jupiter.api.Assertions.*;

/**
 *<h1>ConsumerServiceTest</h1>
 * Test sequence for consumer service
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
class ConsumerServiceTest {
    private final ConsumerService consumerService;
    ConsumerConfig consumer;
    ConsumerDTO consumerDTO;
    ConsumerDTO updatedConsumerDTO;

    @Autowired
    private ConsumerRepository consumerRepository;

    @Autowired
    public ConsumerServiceTest(ConsumerService consumerService) {
        this.consumerService = consumerService;
    }

    @BeforeEach
    void setUp() {
        consumer = new ConsumerConfig(
                1L,
                "TestConsumer",
                1,
                100,
                10,
                "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=1",
                "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=0",
                "http://192.168.1.46:8087/get/modbus.1.inputRegisters.30013_BoilerActivePower"
                );
        consumerDTO = new ConsumerDTO(
                1L,
                "TestConsumer",
                1,
                100,
                10,
                "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=1",
                "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=0",
                "http://192.168.1.46:8087/get/modbus.1.inputRegisters.30013_BoilerActivePower"
        );

        updatedConsumerDTO = new ConsumerDTO(
                1L,
                "TestConsumer",
                10,
                100,
                10,
                "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=1",
                "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=0",
                "http://192.168.1.46:8087/get/modbus.1.inputRegisters.30013_BoilerActivePower"
        );
    }

    @Test
    void addConsumer() {
        assertEquals(consumerService.addConsumer(consumer), ResponseEntity.ok(consumer));
    }

    @Test
    void updateConsumer() {
        consumerService.updateConsumer(consumerDTO.getId(),updatedConsumerDTO);
        assertEquals(consumerService.getConsumerDTO(consumerDTO.getId()).getStatusCode(), HttpStatusCode.valueOf(200));
    }

    @Test
    void deleteConsumer() {
        assertEquals(consumerService.deleteConsumer(consumerDTO.getId()).getStatusCode(), HttpStatusCode.valueOf(200));
    }

}