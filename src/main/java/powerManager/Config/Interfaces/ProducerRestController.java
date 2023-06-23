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
import powerManager.Config.DTO.ProducerDTO;
import powerManager.Config.Service.ProducerService;

import java.util.List;

@Component
@RestController
@RequestMapping("/api/v1/producer")
public class ProducerRestController {

    private final ProducerService producerService;

    @Autowired
    public ProducerRestController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @Operation( summary = "Add a producer" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Producer added",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ProducerDTO.class ) ) } ),
            @ApiResponse( responseCode = "400", description = "Invalid id",
                    content = @Content )} )
    @PostMapping("")
    public String addProducer(@RequestBody ProducerDTO newProducer){
        return producerService.addProducerDTO(newProducer);
    }

    @Operation( summary = "Get all producers" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Producers found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ProducerDTO.class ) ) } ),
    } )
    @GetMapping("")
    public List<ProducerDTO> getAllProducer(){
        return producerService.getAllProducerDTO();
    }

    @Operation( summary = "Get a producer by its id" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Producer found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ProducerDTO.class ) ) } ),
            @ApiResponse( responseCode = "404", description = "Producer not found",
                    content = @Content ) } )
    @GetMapping("{producerId}")
    public ProducerDTO getProducer(@PathVariable Long producerId){
        return producerService.getProducerDTO(producerId);
    }

    @Operation( summary = "Get all producer assigned by config id" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Producers found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ProducerDTO.class ) ) } ),} )
    @GetMapping("config/{configId}")
    public List<ProducerDTO> getAllProducerWithConfigId(@PathVariable Long configId){
        return producerService.getAllProducerWithConfigId((configId));
    }

    @Operation( summary = "Update a producer" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Producer updated",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ProducerDTO.class ) ) } ),
            @ApiResponse( responseCode = "400", description = "Invalid id",
                    content = @Content )} )
    @PutMapping("/{producerId}")
    public ResponseEntity<?> updateProducer(@PathVariable long producerId, @RequestBody ProducerDTO newProducer){
        return producerService.updateProducer(producerId, newProducer);
    }

    @Operation( summary = "Delete a producer" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "Producer deleted"),
            @ApiResponse( responseCode = "400", description = "Producer is still assigned to a configuration"),
            @ApiResponse( responseCode = "404", description = "Producer not found")} )
    @DeleteMapping("/{producerId}")
    public ResponseEntity<?> deleteConsumer(@PathVariable long producerId){
        return producerService.deleteProducer(producerId);
    }
}