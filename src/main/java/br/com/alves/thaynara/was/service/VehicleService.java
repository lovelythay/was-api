package br.com.alves.thaynara.was.service;

import br.com.alves.thaynara.was.domain.Company;
import br.com.alves.thaynara.was.domain.Vehicle;
import br.com.alves.thaynara.was.enums.VehicleStatus;
import br.com.alves.thaynara.was.exception.DuplicateResourceException;
import br.com.alves.thaynara.was.exception.ResourceNotFoundException;
import br.com.alves.thaynara.was.mapper.VehicleMapper;
import br.com.alves.thaynara.was.repository.VehicleRepository;
import br.com.alves.thaynara.was.requests.vehicle.*;
import br.com.alves.thaynara.was.responses.VehicleBodyResponse;
import br.com.alves.thaynara.was.util.DocumentFormatter;
import lombok.RequiredArgsConstructor;
import br.com.alves.thaynara.was.exception.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final CompanyService companyService;
    private final VehicleMapper vehicleMapper;

   public  VehicleBodyResponse save (VehiclePostBodyRequest vehiclePostBodyRequest){

        Company company = companyService.findByIdOrThrowResourceNotFoundException(vehiclePostBodyRequest.companyId());

        if (vehicleRepository.existsByPlate(DocumentFormatter.unformat(vehiclePostBodyRequest.plate()))){
            throw new DuplicateResourceException("Plate already registered");
        }

        if (vehicleRepository.existsByRenavam(DocumentFormatter.unformat(vehiclePostBodyRequest.renavam()))){
            throw new DuplicateResourceException("Renavam already registered");
        }

        return vehicleMapper.toVehicleBodyResponse(vehicleRepository.save(vehicleMapper.toVehicle(vehiclePostBodyRequest, company)));
    }

    public List<VehicleBodyResponse> listAll (){
       return vehicleRepository.findAll().stream().map(vehicleMapper::toVehicleBodyResponse).toList();
    }

    Vehicle findByIdOrThrowResourceNotFoundException (Long id){
       return vehicleRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));
    }

    public VehicleBodyResponse findById (Long id){
       return vehicleMapper.toVehicleBodyResponse(findByIdOrThrowResourceNotFoundException(id));
    }

    public List<VehicleBodyResponse> findByCompany (Long companyId){
       return vehicleRepository.findAllByCompany(companyService.findByIdOrThrowResourceNotFoundException(companyId)).stream().map(vehicleMapper::toVehicleBodyResponse).toList();
    }

    public List<VehicleBodyResponse> findByStatus (VehicleStatus vehicleStatus) {
       return vehicleRepository.findAllByStatus(vehicleStatus).stream().map(vehicleMapper::toVehicleBodyResponse).toList();
    }

    public VehicleBodyResponse replace (VehiclePutBodyRequest vehiclePutBodyRequest, Long id){

       Vehicle vehicle = findByIdOrThrowResourceNotFoundException(id);

       return vehicleMapper.toVehicleBodyResponse(vehicleRepository.save(vehicleMapper.updateVehicle(vehicle, vehiclePutBodyRequest)));
    }

    public VehicleBodyResponse updateStatus(VehicleStatusPatchBodyRequest vehicleStatusPatchBodyRequest, Long id){

       if (vehicleStatusPatchBodyRequest.status() == null) {

           throw new BadRequestException("Status is required");
       }

       Vehicle vehicle = findByIdOrThrowResourceNotFoundException(id);

       if (vehicle.getStatus().equals(vehicleStatusPatchBodyRequest.status())){

           return vehicleMapper.toVehicleBodyResponse(vehicle);
       }

       vehicle.setStatus(vehicleStatusPatchBodyRequest.status());
       return vehicleMapper.toVehicleBodyResponse(vehicleRepository.save(vehicle));

    }

    public VehicleBodyResponse updateCurrentMileage (VehicleCurrentMileagePatchBodyRequest vehicleCurrentMileagePatchBodyRequest, Long id){

        if (vehicleCurrentMileagePatchBodyRequest.currentMileage() == null) {

            throw new BadRequestException("Current mileage is required");
        }

        Vehicle vehicle = findByIdOrThrowResourceNotFoundException(id);

        if (vehicleCurrentMileagePatchBodyRequest.currentMileage() < vehicle.getCurrentMileage()){

            throw  new BadRequestException("The new mileage can't be lower than the current one");
        } else if (vehicleCurrentMileagePatchBodyRequest.currentMileage().equals(vehicle.getCurrentMileage())){
            return vehicleMapper.toVehicleBodyResponse(vehicle);
        }

        vehicle.setCurrentMileage(vehicleCurrentMileagePatchBodyRequest.currentMileage());
        return vehicleMapper.toVehicleBodyResponse(vehicleRepository.save(vehicle));
    }

    public VehicleBodyResponse updateCompany(VehicleCompanyPatchBodyRequest vehicleCompanyPatchBodyRequest, Long id){

       if (vehicleCompanyPatchBodyRequest.companyId() == null){
           throw new BadRequestException("Company id is required");
       }

       Vehicle vehicle = findByIdOrThrowResourceNotFoundException(id);
       Company company = companyService.findByIdOrThrowResourceNotFoundException(vehicleCompanyPatchBodyRequest.companyId());

       if (company.getId().equals(vehicle.getCompany().getId())){
           return vehicleMapper.toVehicleBodyResponse(vehicle);
       }

       vehicle.setCompany(company);
       return vehicleMapper.toVehicleBodyResponse(vehicleRepository.save(vehicle));
    }

    public void delete (Long id){

        Vehicle vehicle = findByIdOrThrowResourceNotFoundException(id);

        this.vehicleRepository.delete(vehicle);
    }

}
