package powerManager.Config.DTO;

import powerManager.Config.Entities.ConsumerConfig;
/**
 *<h1>ConsumerToDTO</h1>
 *  Convert ConsumerDTO object to Consumer object
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
public class ConsumerToDTO {
    public static ConsumerDTO fromDomain(ConsumerConfig consumer){
        return new ConsumerDTO(
                consumer.getId(),
                consumer.getName(),
                consumer.getPriority(),
                consumer.getExpectedConsumption(),
                consumer.getMinRunTime(),
                consumer.getURL_powerOnCmd(),
                consumer.getURL_powerOffCmd(),
                consumer.getURL_actualConsumption(),
                consumer.getMode()
        );
    }
}
