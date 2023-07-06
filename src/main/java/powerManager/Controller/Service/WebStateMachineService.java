package powerManager.Controller.Service;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import powerManager.Config.Repositories.ConfigRepository;
import powerManager.Controller.DTO.WebSystemOverviewDTO;
import powerManager.Controller.Repositories.LastConfigRepository;
import powerManager.Controller.StateMachine.StateMachine;

import java.util.HashMap;
import java.util.Map;

/**
 *<h1>Config WebStateMachineService</h1>
 * Service for statemachine
 * <br>
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
//LOMBOK
@Setter
@Getter
@ToString

@Service
public class WebStateMachineService {
    private final StateMachine stateMachine;
    private final ConfigRepository configRepository;
    private final LastConfigRepository lastConfigRepository;

    @Autowired
    public WebStateMachineService(StateMachine stateMachine, ConfigRepository configRepository, LastConfigRepository lastConfigRepository) {
        this.stateMachine = stateMachine;
        this.configRepository = configRepository;
        this.lastConfigRepository = lastConfigRepository;
    }

    public ResponseEntity<Object> setCommand(boolean command){
        Map<String, String> data = new HashMap<>();
        if (command) {
            if (stateMachine.getConfigId() > 0) {
                stateMachine.setCommandRun(true);
                data.put("message", "OK");
                return new ResponseEntity<>(data,HttpStatus.OK);
            } else {
                data.put("message", "No config loaded");
                return new ResponseEntity<>(data,HttpStatus.NOT_FOUND);
            }
        }
        else{
            stateMachine.setCommandRun(false) ;
            lastConfigRepository.deleteAll();
            data.put("message", "OK");
            return new ResponseEntity<>(data,HttpStatus.OK);
        }
    }

    public ResponseEntity<Object> setConfigId(Long id){
        Map<String, String> data = new HashMap<>();
        if(!stateMachine.isCommandRun()) {
            boolean configExists = configRepository.findById(id).isPresent();
            if (configExists) {
                stateMachine.setConfigId(id);
                data.put("message", "ID " + id + " activated");
                return new ResponseEntity<>(data,HttpStatus.OK);

            } else {
                stateMachine.setConfigId(0L);
                data.put("message", "ID " + id + " not found");
                return new ResponseEntity<>(data,HttpStatus.NOT_FOUND);
            }
        }
        else {
            data.put("message", "Controller already running. Stop controller to activate new configuration");
            return new ResponseEntity<>(data,HttpStatus.BAD_REQUEST);
        }
    }

    public String getActualState(){
        return stateMachine.getActual_State().toString();
    }

    public ResponseEntity<Object> getSystemOverview(){
        Map<String, String> data = new HashMap<>();
        WebSystemOverviewDTO systemOverview = stateMachine.getSystemOverview();
        if (systemOverview != null) {
            return ResponseEntity.ok(systemOverview);
        }
        data.put("message", "System not running");
        return new ResponseEntity<>(data, HttpStatus.OK);
    }
}
