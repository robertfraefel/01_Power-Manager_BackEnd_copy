package powerManager.WebRestController.Service;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import powerManager.Config.Repositories.ConsumerRepository;
import powerManager.Controller.StateMachine.Model.SM_Consumer;
import powerManager.Controller.StateMachine.Model.SortPriority;
import powerManager.Controller.StateMachine.StateMachine;
import powerManager.WebRestController.DTO.WebConsumerDTO;
import powerManager.WebRestController.DTO.WebConsumerToDTO;

import java.util.ArrayList;
import java.util.List;

import static powerManager.Constants.Constants.*;
/**
 *<h1>Config WebConsumerService</h1>
 * Service for all active consumer devices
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
public class WebConsumerService {
    private StateMachine stateMachine;
    private final ConsumerRepository consumerRepository;

    @Autowired
    public WebConsumerService(StateMachine stateMachine, ConsumerRepository consumerRepository) {
        this.stateMachine = stateMachine;
        this.consumerRepository = consumerRepository;
    }

    public List<WebConsumerDTO> getAllConsumerDTO(){
        List<SM_Consumer> allConsumer  = stateMachine.getConsumerList();
        allConsumer.sort(new SortPriority());
        List<WebConsumerDTO> allConsumerDTO = new ArrayList<>();
        for(SM_Consumer consumer : allConsumer){
            allConsumerDTO.add(WebConsumerToDTO.fromDomain(consumer));
        }
        return allConsumerDTO;
    }

    public ResponseEntity<String> setConsumerMode(Long consumerID, Integer mode) {
        if((consumerRepository.findById(consumerID).isPresent() && (mode == auto || mode == permanentOn || mode == permanentOff || mode == ignoreDevice))) {
            stateMachine.ModeChange(consumerID, mode);
            return ResponseEntity.status(HttpStatus.OK).body("Mode changed");
        }
        else
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID " + consumerID + " not found");
    }
}
