package powerManager.Controller.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
/**
 *<h1>ConfigNotFoundExceptionWeb</h1>
 * Exception thrown if configuration not exists
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ConfigNotFoundExceptionWeb extends RuntimeException {
    public ConfigNotFoundExceptionWeb(String message) {
        super(message);
    }
}
