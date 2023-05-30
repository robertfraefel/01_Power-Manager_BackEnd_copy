package powerManager.IoBroker.Schedule;

import lombok.Getter;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import powerManager.IoBroker.Controller.IoBrokerController;
import powerManager.IoBroker.Model.Consumer;
import powerManager.IoBroker.Model.Producer;

import java.util.List;

@Getter
@Service
public class Scheduler {
    List<Consumer> consumers;
    List<Producer> producers;
    final IoBrokerController ioBrokerController;

    public Scheduler(IoBrokerController ioBrokerController) {
        this.ioBrokerController = ioBrokerController;
    }

    @Scheduled(fixedRate = 5000)
    public void scheduler() throws Exception {
        consumers = ioBrokerController.getConsumerFromIoBroker(1L);
        producers = ioBrokerController.getProducerFromIoBroker(1L);
        for(Consumer consumer : consumers){
            System.out.println(consumer.getName());
            System.out.println(consumer.getStatus());
            System.out.println(consumer.getActualConsumption());
        }
        for(Producer producer : producers){
            System.out.println(producer.getName());
            System.out.println(producer.getActualPower());
        }
    }
}
