package powerManager.Config.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
/**
 *<h1>ProducerNotFoundException</h1>
 * Exception thrown if producer not found in database
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ProducerNotFoundException extends RuntimeException {

    public ProducerNotFoundException(String message){
        super(message);
    }
}
