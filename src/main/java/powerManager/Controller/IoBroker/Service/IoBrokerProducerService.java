package powerManager.Controller.IoBroker.Service;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


@Service
@Slf4j
@NoArgsConstructor

public class IoBrokerProducerService {
    private final WebClient webClient  = WebClient.create();
    Mono<Integer> responseMono;
    Integer responseFromClient;

    public Integer getActualPower(String uri){
        responseMono = webClient
                    .get()
                    .uri(uri)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .bodyToMono(Integer.class);

        responseMono.subscribe(response -> {
            responseFromClient = response;
        }, error -> {
            System.out.println("uri" + uri + "not reachable");
            responseFromClient = -1;
        });
        return responseFromClient;
    }
}
