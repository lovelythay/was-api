package br.com.alves.thaynara.was.mapper;

import br.com.alves.thaynara.was.domain.Company;
import br.com.alves.thaynara.was.domain.Vehicle;
import br.com.alves.thaynara.was.requests.vehicle.VehiclePostBodyRequest;
import br.com.alves.thaynara.was.responses.VehicleBodyResponse;
import br.com.alves.thaynara.was.util.PlateFormatter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public abstract class VehicleMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "plate", source = "vehiclePostBodyRequest.plate", qualifiedByName = "unformatPlate")
    @Mapping(target = "company", source = "company")
    public abstract Vehicle toVehicle (VehiclePostBodyRequest vehiclePostBodyRequest, Company company);

    @Named("unformatPlate")
    String unformatPlate(String plate) {
        return PlateFormatter.unformat(plate);
    }

    @Mapping(target = "companyId", source = "company.id")
    @Mapping(target = "plate", source = "plate", qualifiedByName = "formatPlate")
    public abstract VehicleBodyResponse toVehicleBodyResponse (Vehicle vehicle);

    @Named("formatPlate")
    String formatPlate(String plate) { return PlateFormatter.format(plate); }
}
