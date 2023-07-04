package powerManager.WebRestController.DTO;
import powerManager.Controller.StateMachine.Model.SM_Consumer;
/**
 *<h1>WebConsumerToDTO</h1>
 * Convert WebConsumerToDTO object to WebConsumer object
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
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
