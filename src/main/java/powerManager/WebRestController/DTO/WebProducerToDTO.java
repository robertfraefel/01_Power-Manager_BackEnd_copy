package powerManager.WebRestController.DTO;
import powerManager.Controller.StateMachine.Model.SM_Producer;

public class WebProducerToDTO {

    public static WebProducerDTO fromDomain (SM_Producer producer){
        return new WebProducerDTO(
                producer.getId(),
                producer.getName(),
                producer.getActualPower(),
                producer.getStatus()
        );
    }
}