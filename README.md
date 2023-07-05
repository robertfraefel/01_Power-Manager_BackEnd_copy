# 01_Power Manager BackEnd

## Description:

Power manager for smart home application. The power manager can handle three kind of devices:
- consumer
- producer
- house consumption

It is possible to add different devices and also different configurations. 
Each device can be assigned to different configuration. The configuration can be loaded to the power manager. 
All the devices and configuration will be saved in a database. If a configuration is loaded and activated, 
the loadbalancer start to work and balances the available power between the configured consumer devices.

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

###  SQL Database:

    - Configuration
    - Producer devices
    - Consumer devices
    - House consumption devices

###  IO-Broker:

    - Get all devices from repository and get corresponding data form IO Broker
    - Save data in new object
    
###  Rest Controller for running system:
 
    - Acutal status of controller
    - Start with config id
    - Producer devices
    - Consumer devices
    - Mode change

###  Loadbalancer:
    - The loadbalancer balances the available power between the configured consumer devices. 
    Each device has a pre-configured priority in which order the devices will be turned on, if there is enough available power.
    From the actual power of all producer devices, the loadbalancer build an average of the last 100 measuring points.


###  Diagrams:
    -Backend overview:

<img alt="Backend_overview.jpg" height="371" src="Backend_overview.jpg" title="Backend overview" width="500"/>

    -Statemachine:

<img alt="StateMachine.jpg" height="371" src="StateMachine.jpg" title="State machine" width="500"/>

    -Power-balancing:

<img alt="PowerBalancingAlgorithmus.jpg" height="371" src="PowerBalancingAlgorithmus.jpg" title="Power balancing algorithm" width="500"/>![Backend_overview.jpg](..%2F..%2FUsers%2Fandre%2FDownloads%2FStruktogramme-images%2FBackend_overview.jpg)