package powerManager.Config.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ConfigAlreadyExistsException extends RuntimeException  {

    public ConfigAlreadyExistsException(String message){
        super(message);
    }
}

