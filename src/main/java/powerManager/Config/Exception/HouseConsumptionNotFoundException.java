package powerManager.Config.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class HouseConsumptionNotFoundException extends RuntimeException {
    public HouseConsumptionNotFoundException(String message){
        super(message);
    }

}

