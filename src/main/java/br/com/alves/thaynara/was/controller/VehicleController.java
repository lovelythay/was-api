package br.com.alves.thaynara.was.controller;

import br.com.alves.thaynara.was.enums.VehicleStatus;
import br.com.alves.thaynara.was.requests.vehicle.*;
import br.com.alves.thaynara.was.responses.VehicleBodyResponse;
import br.com.alves.thaynara.was.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public ResponseEntity<VehicleBodyResponse> save (@RequestBody VehiclePostBodyRequest vehiclePostBodyRequest){
        return ResponseEntity.ok(vehicleService.save(vehiclePostBodyRequest));
    }

    @GetMapping
    public ResponseEntity<List<VehicleBodyResponse>> list (){
        return ResponseEntity.ok(vehicleService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleBodyResponse> findById (@PathVariable Long id){
        return ResponseEntity.ok(vehicleService.findById(id));
    }

    @GetMapping("/company/{id}")
    public ResponseEntity<List<VehicleBodyResponse>> findByCompany (@PathVariable Long id){
        return ResponseEntity.ok(vehicleService.findByCompany(id));
    }

    @GetMapping("/status")
    public ResponseEntity<List<VehicleBodyResponse>> findByStatus(@RequestParam(required = true) VehicleStatus status){
        return ResponseEntity.ok(vehicleService.findByStatus(status));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleBodyResponse> replace (@PathVariable Long id,@RequestBody VehiclePutBodyRequest vehiclePutBodyRequest){
        return ResponseEntity.ok(vehicleService.replace(vehiclePutBodyRequest, id));
    }

   @PatchMapping("/{id}/status")
    public ResponseEntity<VehicleBodyResponse> updateStatus (@PathVariable Long id, @RequestBody VehicleStatusPatchBodyRequest vehicleStatusPatchBodyRequest) {
        return ResponseEntity.ok(vehicleService.updateStatus(vehicleStatusPatchBodyRequest, id));
   }

    @PatchMapping("/{id}/mileage")
    public ResponseEntity<VehicleBodyResponse> updateCurrentMileage (@PathVariable Long id, @RequestBody VehicleCurrentMileagePatchBodyRequest vehicleCurrentMileagePatchBodyRequest) {
        return ResponseEntity.ok(vehicleService.updateCurrentMileage(vehicleCurrentMileagePatchBodyRequest, id));
    }

    @PatchMapping("/{id}/company")
    public ResponseEntity<VehicleBodyResponse> updateCompany (@PathVariable Long id, @RequestBody VehicleCompanyPatchBodyRequest vehicleCompanyPatchBodyRequest) {
        return ResponseEntity.ok(vehicleService.updateCompany(vehicleCompanyPatchBodyRequest, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id){
        vehicleService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
