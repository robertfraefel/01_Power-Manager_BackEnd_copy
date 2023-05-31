package powerManager.Controller.IoBroker.Service;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.*;



@Service
@Slf4j
@NoArgsConstructor

public class IoBrokerConsumerService {
    private final WebClient webClient  = WebClient.create();

    public Integer getActualConsumption(String uri) {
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
            log.error("WebclientResponseException in getActualConsumption", ex);
            throw ex;
        }catch(Exception ex){
            log.error("Exception in getActualConsumption");
            throw ex;
        }
    }
}
