package powermanager.Controller.LoadBalancer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import powerManager.Controller.LoadBalancer.LoadBalancer;
import powerManager.Controller.StateMachine.Model.SM_Consumer;
import powerManager.Controller.StateMachine.Model.SM_HouseConsumption;
import powerManager.Controller.StateMachine.Model.SM_Producer;
import powerManager.Main;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
/**
 *<h1>LoadBalancerTest</h1>
 * Test sequence for the loadbalancer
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
class LoadBalancerTest {

    private final LoadBalancer loadBalancer;

    List<SM_Producer> producerList = new ArrayList<>();
    List<SM_Consumer> consumerList = new ArrayList<>();
    List<SM_HouseConsumption> houseConsumptionList = new ArrayList<>();

    @Autowired
    public LoadBalancerTest(LoadBalancer loadBalancer) {
        this.loadBalancer = loadBalancer;
    }

    @BeforeEach
    void setUp() {
        producerList.add(new SM_Producer(
                        1L,
                        "SolarPanel_Test",
                        "http://192.168.1.46:8087/get/plenticore.0.devices.local.Home_P",
                        "http://192.168.1.46:8087/get/plenticore.0.devices.local.Pv_P",
                        200,
                        "Off"
                )
        );
        consumerList.add(new SM_Consumer(
                        1L,
                        "BoilerTest",
                        1,
                        200,
                        10,
                        "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=1",
                        "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=0",
                        "http://192.168.1.46:8087/get/modbus.1.inputRegisters.30013_BoilerActivePower",
                        100,
                        "On",
                        5000L,
                        1000L,
                        0,
                        "On"
                )
        );
        houseConsumptionList.add(new SM_HouseConsumption(
                        1L,
                        "HouseConsumption_Test",
                        "http://192.168.1.46:8087/set/javascript.0.Verbrauchsoptimierung.PowerSwitchBoiler?value=1",
                        100
                )
        );

    }

    @Test
    void calculateTotalAvailablePowerTest() {
        assertEquals(loadBalancer.calculateTotalAvailablePower(producerList, houseConsumptionList), 100);
    }
    @Test
    void calculateTotalExpectedConsumptionTest() {
        assertEquals(loadBalancer.calculateTotalExpectedConsumption(consumerList), 200);
    }

    @Test
    void setActualStatusTest(){
        loadBalancer.setActualStatus(consumerList);
        assertEquals(consumerList.get(0).getStatus(), "On");
    }

    @Test
    void setRemainingOnTimeTest(){
        loadBalancer.setActualStatus(consumerList);
        loadBalancer.setRemainingOnTime(consumerList);
        assertEquals(consumerList.get(0).getRemainingOnTime(), 0L);

    }
}

