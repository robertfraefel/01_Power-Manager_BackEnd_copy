package powerManager.Controller.Interfaces;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import powerManager.Controller.DTO.WebConsumerDTO;
import powerManager.Controller.DTO.WebProducerDTO;
import powerManager.Controller.Service.WebConsumerService;
import powerManager.Controller.Service.WebProducerService;
import powerManager.Controller.Service.WebStateMachineService;

import java.util.List;
/**
 *<h1>DeviceRestController</h1>
 * Rest controller for running devices
 *
 *<br>
 * Available methods:
 *</br>
 * <pre>
 *     - getConsumers
 *     - getProducers
 *     - setConfig
 *     - setCommand
 *     - getControllerStatus
 *     - changeMode
 * </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
@Component
@RestController
@RequestMapping("/api/v1/web")
public class DeviceRestController {

    private final WebConsumerService consumerService;
    private final WebProducerService producerService;
    private final WebStateMachineService stateMachineService;

    @Autowired
    public DeviceRestController(WebConsumerService consumerService, WebProducerService producerService, WebStateMachineService stateMachineService) {
        this.consumerService = consumerService;
        this.producerService = producerService;
        this.stateMachineService = stateMachineService;
    }
    @Operation( summary = "Get all active consumers" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Consumers found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = WebConsumerDTO.class ) ) } ),
            @ApiResponse( responseCode = "400", description = "Invalid id",
                    content = @Content )} )
    @GetMapping("/consumer")
    public List<WebConsumerDTO> getConsumers(){return consumerService.getAllConsumerDTO();
    }
    @Operation( summary = "Get all active producers" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Producers found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = WebProducerDTO.class ) ) } ),
            @ApiResponse( responseCode = "400", description = "Invalid id",
                    content = @Content )} )
    @GetMapping("/producer")
    public List<WebProducerDTO> getProducers(){return producerService.getAllProducerDTO();}

    @Operation( summary = "Load config" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Config loaded"),
            @ApiResponse( responseCode = "400", description = "Invalid id")} )
    @PostMapping("/Config/{id}")
    public ResponseEntity<?>  setConfig(@PathVariable Long id){
        return stateMachineService.setConfigId(id);
    }

    @Operation( summary = "Set RUN / STOP command" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Command retrieved"),
            @ApiResponse( responseCode = "400", description = "Invalid command")} )
    @PostMapping("/Command/{command}")
    @Parameter(name = "command", description = "Set boolean 'true' to start controller. Set boolean 'false' to stop controller")
    public ResponseEntity<?> setCommand(@PathVariable Boolean command){
        return stateMachineService.setCommand(command);
    }
    @Operation( summary = "Get status of controller" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Status sent")})
    @GetMapping("/status")
    public String getControllerStatus(){
        return stateMachineService.getActualState();
    }

    @Operation( summary = "Change mode of consumer" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Mode sent")})
    @PutMapping("/consumer/{id}/{mode}")
    public ResponseEntity<?> changeMode(@PathVariable Long id, @PathVariable Integer mode){
       return consumerService.setConsumerMode(id, mode);
    }

    @Operation( summary = "System overview" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "System overview sent")})
    @GetMapping("/overview")
    public ResponseEntity<?> getSystemOverview(){
        return stateMachineService.getSystemOverview();
    }
}
