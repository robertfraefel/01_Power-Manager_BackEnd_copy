package powerManager.Config.DTO;

import powerManager.Config.Entities.Config;
/**
 *<h1>ConfigToDTO</h1>
 * Convert ConfigDTO object to Config object
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
public class ConfigToDTO {
    public static ConfigDTO fromDomain(Config config){
        return new ConfigDTO(
                config.getId(),
                config.getName()
        );
    }
}
