package powerManager.Config.DTO;

import powerManager.Config.Entities.ProducerConfig;
/**
 *<h1>ProducerToDTO</h1>
 *  Convert ProducerDTO object to Producer object
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
public class ProducerToDTO {
    public static ProducerDTO fromDomain (ProducerConfig producer){
        return new ProducerDTO(
                producer.getId(),
                producer.getName(),
                producer.getURL_actualPower(),
                producer.getURL_actualConsumption()
        );
    }
}
