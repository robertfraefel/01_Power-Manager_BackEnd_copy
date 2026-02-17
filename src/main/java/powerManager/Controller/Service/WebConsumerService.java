package powerManager.Controller.Service;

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
import powerManager.Controller.DTO.WebConsumerDTO;
import powerManager.Controller.DTO.WebConsumerToDTO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public ResponseEntity<Object> setConsumerMode(Long consumerID, Integer mode) {
        Map<String, String> data = new HashMap<>();

        boolean validMode = (mode == auto || mode == permanentOn || mode == permanentOff || mode == ignoreDevice);
        if (!validMode) {
            data.put("message", "Invalid mode");
            return new ResponseEntity<>(data, HttpStatus.BAD_REQUEST);
        }

        var maybeConsumer = consumerRepository.findById(consumerID);
        if (maybeConsumer.isEmpty()) {
            data.put("message", "ID " + consumerID + " not found");
            return new ResponseEntity<>(data, HttpStatus.NOT_FOUND);
        }

        var consumer = maybeConsumer.get();
        consumer.setMode(mode);
        consumerRepository.save(consumer);

        stateMachine.ModeChange(consumerID, mode);
        data.put("message", "Mode changed");
        return new ResponseEntity<>(data, HttpStatus.OK);
    }
}
