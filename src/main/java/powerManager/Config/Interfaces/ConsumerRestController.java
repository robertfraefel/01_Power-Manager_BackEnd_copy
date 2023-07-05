package powerManager.Config.Interfaces;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import powerManager.Config.DTO.ConsumerDTO;
import powerManager.Config.Service.ConsumerService;

import java.util.List;
/**
 *<h1>ConsumerRestController</h1>
 * Rest controller for conusmer devices
 *
 *<br>
 * Available methods:
 *</br>
 * <pre>
 *     - addConsumer
 *     - getAllConsumer
 *     - getConsumer
 *     - getAllConsumerWithConfigId (Do not use - will be deprecated soon)
 *     - updateConsumer
 *     - deleteConsumer
 *
 * </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
@Component
@RestController
@RequestMapping("/api/v1/consumer")
public class ConsumerRestController {

    private final ConsumerService consumerService;

    @Autowired
    public ConsumerRestController(ConsumerService consumerService) {
        this.consumerService = consumerService;
    }

    @Operation( summary = "Add a consumer" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Consumer added",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ConsumerDTO.class ) ) } ),
            @ApiResponse( responseCode = "400", description = "Invalid id",
                    content = @Content )} )
    @PostMapping("")
    public ResponseEntity<?> addConsumer(@RequestBody ConsumerDTO newConsumer){
        return consumerService.addConsumerDTO(newConsumer);
    }

    @Operation( summary = "Get all consumers" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Consumers found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ConsumerDTO.class ) ) } ),
                } )
    @GetMapping("")
    public ResponseEntity<List<ConsumerDTO>> getAllConsumer(){
        return consumerService.getAllConsumerDTO();
    }

    @Operation( summary = "Get a consumer by its id" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Consumer found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ConsumerDTO.class ) ) } ),
            @ApiResponse( responseCode = "404", description = "Consumer not found",
                    content = @Content ) } )
    @GetMapping("/{consumerId}")
    public ResponseEntity<ConsumerDTO> getConsumer(@PathVariable Long consumerId){
        return consumerService.getConsumerDTO(consumerId);
    }

    @Operation( summary = "Get all consumer assigned by config id" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Consumers found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ConsumerDTO.class ) ) } ),} )
    @GetMapping("/config/{configId}")
    public ResponseEntity<List<ConsumerDTO>> getAllConsumerWithConfigId(@PathVariable Long configId){
        return consumerService.getAllConsumerWithConfigId(configId);
    }

    @Operation( summary = "Update a consumer" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Consumer updated",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ConsumerDTO.class ) ) } ),
            @ApiResponse( responseCode = "400", description = "Invalid id",
                    content = @Content )} )
    @PutMapping("/{consumerId}")
    public ResponseEntity<?> updateConsumer(@PathVariable long consumerId, @RequestBody ConsumerDTO Consumer){
        return consumerService.updateConsumer(consumerId, Consumer);
    }

    @Operation( summary = "Delete a consumer" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Consumer deleted"),
            @ApiResponse( responseCode = "400", description = "Consumer is still assigned to a configuration"),
            @ApiResponse( responseCode = "404", description = "Consumer not found")} )
    @DeleteMapping("/{consumerId}")
    public ResponseEntity<?> deleteConsumer(@PathVariable long consumerId){
        return consumerService.deleteConsumer(consumerId);
    }

}
