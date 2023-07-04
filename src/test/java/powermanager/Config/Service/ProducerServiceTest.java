package powermanager.Config.Service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import powerManager.Config.DTO.ProducerDTO;
import powerManager.Config.Entities.ProducerConfig;
import powerManager.Config.Repositories.ProducerRepository;
import powerManager.Config.Service.ProducerService;
import powerManager.Main;
import static org.junit.jupiter.api.Assertions.*;

/**
 *<h1>ProducerServiceTest</h1>
 * Test sequence for producer service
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
class ProducerServiceTest {
    private final ProducerService producerService;
    ProducerConfig producer;
    ProducerDTO producerDTO;
    ProducerDTO updatedProducerDTO;

    @Autowired
    private ProducerRepository producerRepository;

    @Autowired
    public ProducerServiceTest(ProducerService producerService) {
        this.producerService = producerService;
    }

    @BeforeEach
    void setUp() {
        producer = new ProducerConfig(
                1L,
                "TestConsumer",
                "http://192.168.1.46:8087/get/plenticore.0.devices.local.Home_P",
                "http://192.168.1.46:8087/get/plenticore.0.devices.local.Pv_P"
        );
        producerDTO = new ProducerDTO(
                1L,
                "TestConsumer",
                "http://192.168.1.46:8087/get/plenticore.0.devices.local.Home_P",
                "http://192.168.1.46:8087/get/plenticore.0.devices.local.Pv_P"
        );

        updatedProducerDTO = new ProducerDTO(
                1L,
                "TestConsumer",
                "http://192.168.1.46:8087/get/plenticore.0.devices.local.Home_P",
                "http://192.168.1.46:8087/get/plenticore.0.devices.local.Pv_P"
        );
    }

    @Test
    void addProducer() {
        assertEquals(producerService.addProducer(producer), ResponseEntity.ok(producer));
    }

    @Test
    void updateProducer() {
        producerService.updateProducer(producerDTO.getId(),updatedProducerDTO);
        assertEquals(producerService.getProducerDTO(producerDTO.getId()).getStatusCode(), HttpStatusCode.valueOf(200));
    }

    @Test
    void deleteProducer() {
        assertEquals(producerService.deleteProducer(producerDTO.getId()).getStatusCode(), HttpStatusCode.valueOf(200));
    }
}