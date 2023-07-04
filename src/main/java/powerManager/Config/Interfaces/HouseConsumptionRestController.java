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
import powerManager.Config.DTO.HouseConsumptionDTO;
import powerManager.Config.DTO.ProducerDTO;
import powerManager.Config.Service.HouseConsumptionService;

import java.util.List;
/**
 *<h1>HouseConsumptionRestController</h1>
 * Rest controller for house consumption devices
 *
 *<br>
 * Available methods:
 *</br>
 * <pre>
 *     - addHouseConsumption
 *     - getAllHouseConsumption
 *     - getHouseConsumption
 *     - getAllHouseConsumptionWithConfigId (Do not use - will be deprecated soon)
 *     - updateHouseConsumption
 *     - deleteHouseConsumption
 *
 * </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
@Component
@RestController
@RequestMapping("/api/v1/houseConsumption")
public class HouseConsumptionRestController {

    private final HouseConsumptionService houseConsumptionService;

    @Autowired
    public HouseConsumptionRestController(HouseConsumptionService houseConsumptionService) {
        this.houseConsumptionService = houseConsumptionService;
    }
    @Operation( summary = "Add a house consumption device" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "House consumption device added",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = HouseConsumptionDTO.class ) ) } ),
            @ApiResponse( responseCode = "400", description = "Invalid id",
                    content = @Content )} )
    @PostMapping("")
    public ResponseEntity<?> addHouseConsumption(@RequestBody HouseConsumptionDTO newHouseConsumption){
        return houseConsumptionService.addHouseConsumptionDTO(newHouseConsumption);
    }

    @Operation( summary = "Get all house consumption devices" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "house consumption devices found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = HouseConsumptionDTO.class ) ) } ),
    } )
    @GetMapping("")
    public ResponseEntity<List<HouseConsumptionDTO>> getAllHouseConsumption(){
        return houseConsumptionService.getAllHouseConsumptionDTO();
    }

    @Operation( summary = "Get a house consumption device by its id" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "House consumption device found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = HouseConsumptionDTO.class ) ) } ),
            @ApiResponse( responseCode = "404", description = "Consumer not found",
                    content = @Content ) } )
    @GetMapping("{houseConsumptionId}")
    public ResponseEntity<HouseConsumptionDTO> getHouseConsumption(@PathVariable Long houseConsumptionId){
        return houseConsumptionService.getHouseConsumptionDTO(houseConsumptionId);
    }
    @Operation( summary = "Get all house consumption devices assigned by config id" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "House consumption device found",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = HouseConsumptionDTO.class ) ) } ),} )
    @GetMapping("config/{configId}")
    public ResponseEntity<List<HouseConsumptionDTO>> getAllHouseConsumptionWithConfigId(@PathVariable Long configId){
        return houseConsumptionService.getAllHouseConsumptionWithConfigId((configId));
    }

    @Operation( summary = "Update a house consumption device" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "House consumption device updated",
                    content = { @Content( mediaType = "application/json",
                            schema = @Schema( implementation = ProducerDTO.class ) ) } ),
            @ApiResponse( responseCode = "400", description = "Invalid id",
                    content = @Content )} )
    @PutMapping("/{houseConsumptionId}")
    public ResponseEntity<?> updateHouseConsumption(@PathVariable long houseConsumptionId, @RequestBody HouseConsumptionDTO houseConsumption){
        return houseConsumptionService.updateHouseConsumption(houseConsumptionId, houseConsumption);
    }

    @Operation( summary = "Delete a house consumption device" )
    @ApiResponses( {
            @ApiResponse( responseCode = "200", description = "House consumption device deleted"),
            @ApiResponse( responseCode = "400", description = "House consumption device  is still assigned to a configuration"),
            @ApiResponse( responseCode = "404", description = "House consumption device  not found")} )
    @DeleteMapping("/{houseConsumptionId}")
    public ResponseEntity<?> deleteHouseConsumption(@PathVariable long houseConsumptionId){
        return houseConsumptionService.deleteHouseConsumption(houseConsumptionId);
    }
}
