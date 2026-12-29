package br.com.alves.thaynara.was.service;

import br.com.alves.thaynara.was.domain.Company;
import br.com.alves.thaynara.was.exception.DuplicateResourceException;
import br.com.alves.thaynara.was.mapper.VehicleMapper;
import br.com.alves.thaynara.was.repository.VehicleRepository;
import br.com.alves.thaynara.was.requests.vehicle.VehiclePostBodyRequest;
import br.com.alves.thaynara.was.responses.VehicleBodyResponse;
import br.com.alves.thaynara.was.util.DocumentFormatter;
import lombok.RequiredArgsConstructor;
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

        return  vehicleMapper.toVehicleBodyResponse(vehicleRepository.save(vehicleMapper.toVehicle(vehiclePostBodyRequest,company)));
    }

    public List<VehicleBodyResponse> listAll (){
       return vehicleRepository.findAll().stream().map(vehicleMapper::toVehicleBodyResponse).toList();
    }
}
