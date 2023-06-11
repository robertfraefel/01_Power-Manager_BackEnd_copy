package powerManager.Config.DTO;


import powerManager.Config.Entities.ConsumerConfig;


public class ConsumerToDTO {
    public static ConsumerDTO fromDomain(ConsumerConfig consumer){
        return new ConsumerDTO(
                consumer.getId(),
                consumer.getName(),
                consumer.getPriority(),
                consumer.getExpectedConsumption(),
                consumer.getMinRunTime(),
                consumer.getURL_powerOnCmd(),
                consumer.getURL_powerOffCmd(),
                consumer.getURL_actualConsumption()
        );
    }
}
