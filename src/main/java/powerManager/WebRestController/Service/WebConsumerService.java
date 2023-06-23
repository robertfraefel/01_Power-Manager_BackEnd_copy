package powerManager.WebRestController.Service;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import powerManager.Controller.StateMachine.Model.SM_Consumer;
import powerManager.Controller.StateMachine.Model.SortPriority;
import powerManager.Controller.StateMachine.StateMachine;
import powerManager.WebRestController.DTO.WebConsumerDTO;
import powerManager.WebRestController.DTO.WebConsumerToDTO;

import java.util.ArrayList;
import java.util.List;

//LOMBOK
@NoArgsConstructor
@Setter
@Getter
@ToString

@Service
public class WebConsumerService {
    private StateMachine stateMachine;

    @Autowired
    public WebConsumerService(StateMachine stateMachine) {
        this.stateMachine = stateMachine;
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

}
