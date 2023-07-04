package powerManager.WebRestController.Service;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import powerManager.Config.Repositories.ConfigRepository;
import powerManager.Controller.Entities.LastConfig;
import powerManager.Controller.Repositories.LastConfigRepository;
import powerManager.Controller.StateMachine.StateMachine;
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

    public ResponseEntity<String> setCommand(boolean command){
        if (command) {
            if (stateMachine.getConfigId() > 0) {
                stateMachine.setCommandRun(true);
                return ResponseEntity.status(HttpStatus.OK).body("OK");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No config loaded");
            }
        }
        else{
            stateMachine.setCommandRun(false) ;
            lastConfigRepository.deleteAll();
            return ResponseEntity.status(HttpStatus.OK).body("OK");
        }
    }

    public ResponseEntity<String> setConfigId(Long id){
        if(!stateMachine.isCommandRun()) {
            boolean configExists = configRepository.findById(id).isPresent();
            if (configExists) {
                stateMachine.setConfigId(id);
                LastConfig lastConfig = new LastConfig(id, configRepository.findById(id).get().getName());
                lastConfigRepository.deleteAll();
                lastConfigRepository.save(lastConfig);
                return ResponseEntity.status(HttpStatus.OK).body("ID " + id + " activated");
            } else {
                stateMachine.setConfigId(0L);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID " + id + " not found");
            }
        }
        else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Controller already running. Stop controller to activate new configuration");
        }
    }

    public String getActualState(){
        return stateMachine.getActual_State().toString();
    }
}
