package powerManager.Controller.LoadBalancer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import powerManager.Controller.IoBroker.Service.IoBrokerConsumerService;
import powerManager.Controller.IoBroker.Service.IoBrokerProducerService;
import powerManager.Controller.StateMachine.Model.SM_Consumer;
import powerManager.Controller.StateMachine.Model.SM_Producer;
import powerManager.Controller.StateMachine.Model.SortPriority;

import java.util.List;

import static powerManager.Constants.Constants.switchingThreshold;

@Controller
public class LoadBalancer {

    private final IoBrokerConsumerService ioBrokerConsumerService;
    private final IoBrokerProducerService ioBrokerProducerService;

    @Autowired
    public LoadBalancer(IoBrokerConsumerService ioBrokerConsumerService,
                        IoBrokerProducerService ioBrokerProducerService){
        this.ioBrokerConsumerService = ioBrokerConsumerService;
        this.ioBrokerProducerService = ioBrokerProducerService;
    }

    private Integer calculateTotalAvailablePower(List<SM_Producer> producerList){
        Integer power = 0;
        for(SM_Producer producer : producerList){
            power += producer.getActualPower();

        }
        return power;
    }
    private Integer calculateTotalExpectedConsumption(List<SM_Consumer> ConsumerList){
        Integer expectedConsumption = 0;
        for(SM_Consumer consumer : ConsumerList){
            expectedConsumption += consumer.getExpectedConsumption();

        }
        return expectedConsumption;
    }
    public void setActualConsumption(List<SM_Consumer> consumerList){
        for (SM_Consumer smConsumer : consumerList) {
            smConsumer
                    .setActualConsumption(
                            ioBrokerConsumerService
                                    .getActualConsumption(
                                            smConsumer
                                                    .getURL_actualConsumption()));

        }
    }
    public void setActualStatus(List<SM_Consumer> consumerList){
        for (SM_Consumer smConsumer : consumerList) {
            if(smConsumer.getActualConsumption() != null && smConsumer.getActualConsumption()> switchingThreshold ) {
                smConsumer.setStatus("On");
            } else {
                smConsumer.setStatus("Off");
            }
        }
    }
    public void getActualPower(List<SM_Producer> producerList){
        for (SM_Producer smProducer : producerList) {
            smProducer
                    .setActualPower(
                            ioBrokerProducerService
                                    .getActualPower(
                                            smProducer
                                                    .getURL_actualPower()));

        }
    }
    public void powerBalancing(List<SM_Producer> producerList, List<SM_Consumer> consumerList ){
        Integer totalPower = calculateTotalAvailablePower(producerList);
        Integer expectedConsumption = calculateTotalExpectedConsumption(consumerList);
        Integer remainingPower = totalPower;

        System.out.println("Total power available: " + totalPower +"\n" + "Total expected consumption: " +expectedConsumption );
        consumerList.sort(new SortPriority());
        for(SM_Consumer consumer : consumerList){
            if(consumer.getStatus().equals("On")){
                remainingPower -= consumer.getActualConsumption();
            }
        }
        System.out.println("Remaining Power : " + remainingPower);

            }
}
