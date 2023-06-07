package powerManager.Controller.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ConfigNotFoundExceptionWeb extends RuntimeException {
    public ConfigNotFoundExceptionWeb(String message) {
        super(message);
    }
}
