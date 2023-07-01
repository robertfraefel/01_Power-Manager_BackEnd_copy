package powerManager.WebRestController.DTO;
import powerManager.Controller.StateMachine.Model.SM_Consumer;

public class WebConsumerToDTO {

    public static WebConsumerDTO fromDomain (SM_Consumer consumer){
        return new WebConsumerDTO(
                consumer.getId(),
                consumer.getName(),
                consumer.getActualConsumption(),
                consumer.getStatus(),
                consumer.getRemainingOnTime(),
                consumer.getMode()
        );
    }
}
