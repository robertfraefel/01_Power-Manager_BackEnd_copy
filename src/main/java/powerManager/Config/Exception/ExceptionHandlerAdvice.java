package powerManager.Config.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class ExceptionHandlerAdvice {
    @ExceptionHandler(ConsumerNotFoundException.class)
    public ResponseEntity<String> handleException(ConsumerNotFoundException e) {
        // log exception
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: " + e.getMessage());
    }
    @ExceptionHandler(ProducerNotFoundException.class)
    public ResponseEntity<String> handleException(ProducerNotFoundException e) {
        // log exception
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: " + e.getMessage());
    }
    @ExceptionHandler(ConfigNotFoundException.class)
    public ResponseEntity<String> handleException(ConfigNotFoundException e) {
        // log exception
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: " + e.getMessage());
    }
    @ExceptionHandler(ConfigAlreadyExistsException.class)
    public ResponseEntity<String> handleException(ConfigAlreadyExistsException e) {
        // log exception
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: " + e.getMessage());
    }
}

