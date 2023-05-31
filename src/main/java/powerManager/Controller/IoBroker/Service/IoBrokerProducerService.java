package powerManager.Controller.IoBroker.Service;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;


@Service
@Slf4j
@NoArgsConstructor

public class IoBrokerProducerService {
    private final WebClient webClient  = WebClient.create();

    public Integer getActualPower(String uri){
        try{
            return webClient
                    .get()
                    .uri(uri)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .bodyToMono(Integer.class)
                    .block();
        } catch (WebClientResponseException ex) {
            log.error("Error Response code is {} and the response body is {}" , ex.getStatusCode(),ex.getResponseBodyAsString());
            log.error("WebclientResponseException in getActualPower", ex);
            throw ex;
        }catch(Exception ex){
            log.error("Exception in getActualPower");
            throw ex;
        }

    }
    private static class LogicException extends RuntimeException {}

}
