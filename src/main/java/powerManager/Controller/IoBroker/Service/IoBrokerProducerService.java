package powerManager.Controller.IoBroker.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import powerManager.Controller.StateMachine.Model.SM_Producer;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

import java.io.IOException;

/**
 *<h1>IO-Broker producer service</h1>
 * Get values from a producer device at the IO-Broker
 * <br>
 * <br>
 * <b>NOTE:</b>
 *  Uses the Simple-api at the IO Broker  (<a href="https://github.com/ioBroker/ioBroker.simple-api">Link to Github ioBroker.simple-api </a>)
 * <pre>
 *  - Endpoints URI must include the "get"
 *  - The parameter "val" is filtered of the response and sent back as return value
 *  </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   11.06.2023
 */
@Service
@Slf4j
@NoArgsConstructor
public class IoBrokerProducerService {

    private final WebClient webClient  = WebClient
            .builder()
            .clientConnector(new ReactorClientHttpConnector(HttpClient.newConnection()
                    .compress(true).wiretap(true)))
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader("apikey", "somekey").build();

    Mono<String> responseMono;

    /**
     * This method connect a Rest API from the IO Broker and get the actual power
     * @param smProducer Producer
     * @return (Integer) actual Power
     */
    public void getActualPower(SM_Producer smProducer){
        responseMono = webClient
                    .get()
                    .uri(smProducer.getURL_actualPower())
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .bodyToMono(String.class);

        responseMono.subscribe(response -> {
            smProducer.setActualPower(parseJsonAndFilter(response));
        }, error -> {
            System.out.println("uri " + smProducer.getActualPower() + " not reachable");
            smProducer.setActualPower(0);
        });
    }

    /**
     * This method filters the answer and looks for the keyword val
     * @param responseBody Response from webClient
     * @return Integer actual power of the producer device
     */
    private static Integer parseJsonAndFilter(String responseBody) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            JsonNode valueNode = jsonNode.get("val");
            if (valueNode != null) {
                return valueNode.intValue();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }
}
