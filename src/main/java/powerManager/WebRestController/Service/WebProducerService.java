package powerManager.WebRestController.Service;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import powerManager.Controller.StateMachine.Model.SM_Producer;
import powerManager.Controller.StateMachine.StateMachine;
import powerManager.WebRestController.DTO.WebProducerDTO;
import powerManager.WebRestController.DTO.WebProducerToDTO;

import java.util.ArrayList;
import java.util.List;
/**
 *<h1>Config WebProducerService</h1>
 * Service for all active producer devices
 * <br>
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
//LOMBOK
@NoArgsConstructor
@Setter
@Getter
@ToString

@Service
public class WebProducerService {
    private StateMachine stateMachine;

    @Autowired
    public WebProducerService(StateMachine stateMachine) {
        this.stateMachine = stateMachine;
    }

    public List<WebProducerDTO> getAllProducerDTO(){
        List<SM_Producer> allProducer  = stateMachine.getProducerList();
        List<WebProducerDTO> allProducerDTO = new ArrayList<>();
        for(SM_Producer producer : allProducer){
            allProducerDTO.add(WebProducerToDTO.fromDomain(producer));
        }
        return allProducerDTO;
    }

}
