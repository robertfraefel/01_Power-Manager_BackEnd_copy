package powerManager.Controller.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
/**
 *<h1>ExceptionHandlerAdvice</h1>
 *
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
@ControllerAdvice
public class ExceptionHandlerAdviceWeb {
    @ExceptionHandler(ConfigNotFoundExceptionWeb.class)
    public ResponseEntity<String> handleException(ConfigNotFoundExceptionWeb e) {
        // log exception
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: " + e.getMessage());
    }

}
