package powerManager.WebRestController.DTO;
import powerManager.Controller.StateMachine.Model.SM_Producer;
/**
 *<h1>WebProducerToDTO</h1>
 * Convert WebProducerToDTO object to WebProducer object
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
public class WebProducerToDTO {

    public static WebProducerDTO fromDomain (SM_Producer producer){
        return new WebProducerDTO(
                producer.getId(),
                producer.getName(),
                producer.getActualPower()
        );
    }
}