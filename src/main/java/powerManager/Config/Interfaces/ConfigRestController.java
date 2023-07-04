package powerManager.Config.Interfaces;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import powerManager.Config.DTO.ConfigDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.Config.Service.ConfigService;

import java.util.List;
/**
 *<h1>ConfigRestController</h1>
 * Rest controller for configuration
 *
 *<br>
 * Available methods:
 *</br>
 * <pre>
 *     - addConfig
 *     - getAllConfigs
 *     - getConfig
 *     - getAllConsumersAssignedToConfigId
 *     - getAllProducersAssignedToConfigId
 *     - getAllHouseConsumptionsAssignedToConfigId
 *     - addConsumer
 *     - addProducer
 *     - addHouseConsumption
 *     - deleteConsumer
 *     - deleteProducer
 *     - deleteHouseConsumption
 *     - updateConfig
 * </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
@Component
@RestController
@RequestMapping("/api/v1/config")
public class ConfigRestController {

    private final ConfigService configService;

    @Autowired
    public ConfigRestController(ConfigService configService) {
        this.configService = configService;
    }

    @Operation( summary = "Add a configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Configuration added",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ConfigDTO.class ) ) } ),
            @ApiResponse( responseCode = "400", description = "Invalid id",
                    content = @Content )} )
    @PostMapping("")
    public ResponseEntity<?> addConfig(@RequestBody ConfigDTO newConfig) {
        return configService.addConfigDTO(newConfig);
    }

    @Operation( summary = "Get all configurations" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Configurations found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ConfigDTO.class ) ) } ),
    } )
    @GetMapping("")
    public ResponseEntity<List<ConfigDTO>> getAllConfigs() {
        return configService.getAllConfigDTO();
    }

    @Operation( summary = "Get a Configuration by its id" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Configuration found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ConfigDTO.class ) ) } ),
            @ApiResponse( responseCode = "404", description = "Configuration not found",
                    content = @Content ) } )
    @GetMapping("/{id}")
    public ResponseEntity<ConfigDTO> getConfig(@PathVariable Long id) {
        return configService.getConfigDTO(id);
    }

    @Operation( summary = "Get all consumer assigned to configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "The query was successful"),
            @ApiResponse( responseCode = "404", description = "The query was not successful") } )
    @GetMapping("/consumer/{configId}")
    public ResponseEntity<?> getAllConsumersAssignedToConfigId(@PathVariable Long configId) {
        return configService.findAllConsumerById(configId);
    }

    @Operation( summary = "Get all producer assigned to configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "The query was successful"),
            @ApiResponse( responseCode = "404", description = "The query was not successful") } )
    @GetMapping("/producer/{configId}")
    public ResponseEntity<?> getAllProducersAssignedToConfigId(@PathVariable Long configId) {
        return configService.findAllProducersById(configId);
    }

    @Operation( summary = "Get all house consumption devices assigned to configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "The query was successful"),
            @ApiResponse( responseCode = "404", description = "The query was not successful") } )
    @GetMapping("/houseConsumption/{configId}")
    public ResponseEntity<?> getAllHouseConsumptionsAssignedToConfigId(@PathVariable Long configId) {
        return configService.findAllHouseConsumptionsById(configId);
    }

    @Operation( summary = "Assign consumer to a configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Consumer assigned to configuration"),
            @ApiResponse( responseCode = "404", description = "Consumer not assigned to configuration") } )
    @PostMapping("/consumer/{configId}/{consumerId}")
    public ResponseEntity<?> addConsumer(@PathVariable Long configId, @PathVariable Long consumerId) {
        return configService.addConsumer(configId, consumerId);
    }

    @Operation( summary = "Assign producer to a configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Producer assigned to configuration"),
            @ApiResponse( responseCode = "404", description = "Producer not assigned to configuration") } )
    @PostMapping("/producer/{configId}/{producerId}")
    public ResponseEntity<?> addProducer(@PathVariable Long configId, @PathVariable Long producerId) {
       return configService.addProducer(configId, producerId);
    }

    @Operation( summary = "Assign House consumption to a configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "House consumption assigned to configuration"),
            @ApiResponse( responseCode = "404", description = "House consumption not assigned to configuration") } )
    @PostMapping("/houseConsumption/{configId}/{houseConsumptionId}")
    public ResponseEntity<?> addHouseConsumption(@PathVariable Long configId, @PathVariable Long houseConsumptionId) {
        return configService.addHouseConsumption(configId, houseConsumptionId);
    }

    @Operation( summary = "Delete consumer from a configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Consumer deleted from configuration"),
            @ApiResponse( responseCode = "404", description = "Consumer not deleted from configuration") } )
    @DeleteMapping("/consumer/{configId}/{consumerId}")
    public ResponseEntity<?>  deleteConsumer(@PathVariable Long configId, @PathVariable Long consumerId) {
        return configService.deleteConsumer(configId, consumerId);
    }

    @Operation( summary = "Delete producer from a configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Producer deleted from configuration"),
            @ApiResponse( responseCode = "404", description = "Producer not deleted from configuration") } )
    @DeleteMapping("/producer/{configId}/{producerId}")
    public ResponseEntity<?> deleteProducer(@PathVariable Long configId, @PathVariable Long producerId) {
        return configService.deleteProducer(configId, producerId);
    }

    @Operation( summary = "Delete House consumption from a configuration" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "House consumption deleted from configuration"),
            @ApiResponse( responseCode = "404", description = "House consumption not deleted from configuration") } )
    @DeleteMapping("/houseConsumption/{configId}/{houseConsumptionId}")
    public ResponseEntity<?> deleteHouseConsumption(@PathVariable Long configId, @PathVariable Long houseConsumptionId) {
        return configService.deleteHouseConsumption(configId, houseConsumptionId);
    }

    @Operation( summary = "Update a Configuration by its id" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Configuration found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ConfigDTO.class ) ) } ),
            @ApiResponse( responseCode = "404", description = "Configuration not found"),
            @ApiResponse( responseCode = "409", description = "Configuration ID does not match")
    } )
    @PutMapping("/{id}")
    public ResponseEntity<?> updateConfig(@PathVariable long id, @RequestBody ConfigDTO config) {
        return configService.updateConfig(id, config);
    }

    @Operation( summary = "Delete config" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Configuration deleted"),
            @ApiResponse( responseCode = "404", description = "Configuration not deleted") } )
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteConfig(@PathVariable Long id) {
        return configService.deleteConfig(id);
    }
}