# 01_Power Manager BackEnd

## Description:

Power manager for smart home application. The power manager can handle three kind of devices:
- consumer
- producer
- house consumption

It is possible to add different devices and also different configurations. 
Each device can be assigned to different configuration. The configuration can be loaded to the power manager. 
All the devices and configuration will be saved in a database If a configuration is loaded and activated, the loadbalancer start to work.

## RestController for configure system:

    - Configuration    
        - addConfig
        - getAllConfigs
        - getConfig
        - getAllConsumersAssignedToConfigId
        - getAllProducersAssignedToConfigId
        - getAllHouseConsumptionsAssignedToConfigId
        - addConsumer
        - addProducer
        - addHouseConsumption
        - deleteConsumer
        - deleteProducer
        - deleteHouseConsumption
        - updateConfig
        
    - Producer devices
        - addProducer
        - getAllProducer
        - getProducer
        - getAllProducerWithConfigId (Do not use - will be deprecated soon)
        - updateProducer
        - deleteProducer

    - Consumer devices
        - addConsumer
        - getAllConsumer
        - getConsumer
        - getAllConsumerWithConfigId (Do not use - will be deprecated soon)
        - updateConsumer
        - deleteConsumer

    - House consumption devices
        - addHouseConsumption
        - getAllHouseConsumption
        - getHouseConsumption
        - getAllHouseConsumptionWithConfigId (Do not use - will be deprecated soon)
        - updateHouseConsumption
        - deleteHouseConsumption

###  Save to SQL Database:

    - Configuration
    - Producer devices
    - Consumer devices
    - House consumption devices

###  Get Data from IO-Broker:

    - Get all devices from repository and get corresponding data form IO Broker
    - Save data in new object
    
###  Rest Controller for running system:
 
    - Acutal status of controller
    - Start with config id
    - Producer devices
    - Consumer devices
    - Mode change
 

![PowerManager_DataFlow_SQL](https://github.com/AndreasBartholdi/01_Configuration_Test/assets/129902969/60f0a3f0-8a9b-44d8-ab14-32945ab68db4)
[Struktogramme.pdf.url](..%2F..%2FUsers%2Fandre%2FAppData%2FLocal%2FTemp%2FStruktogramme.pdf.url)