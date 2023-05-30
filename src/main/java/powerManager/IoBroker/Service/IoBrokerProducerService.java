package powerManager.IoBroker.Service;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import powerManager.IoBroker.Model.Producer;

import java.util.Objects;

@Service
@Slf4j
@NoArgsConstructor

public class IoBrokerProducerService {
    private final WebClient webClient  = WebClient.create();

    public Producer getActualPower(String uri){
        return Objects.requireNonNull(this.webClient.get().uri(uri)
                .retrieve()
                .bodyToMono(Producer.class)
                .block());

    }
}
