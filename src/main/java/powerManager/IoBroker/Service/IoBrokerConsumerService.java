package powerManager.IoBroker.Service;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import powerManager.IoBroker.Model.Consumer;

import java.util.Objects;

@Service
@Slf4j
@NoArgsConstructor

public class IoBrokerConsumerService {
    private final WebClient webClient  = WebClient.create();

    public Consumer getActualConsumption(String uri){
        return Objects.requireNonNull(this.webClient.get().uri(uri)
                .retrieve()
                .bodyToMono(Consumer.class)
                .block());

    }
}
