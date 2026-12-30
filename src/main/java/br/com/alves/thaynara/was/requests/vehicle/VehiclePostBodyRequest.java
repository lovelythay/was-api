package br.com.alves.thaynara.was.requests.vehicle;

import br.com.alves.thaynara.was.enums.VehicleStatus;
import br.com.alves.thaynara.was.enums.VehicleType;

public record VehiclePostBodyRequest(String plate, String renavam, String brand, String model,
                                     Integer manufactureYear, Integer modelYear, VehicleType type, VehicleStatus status,
                                     Integer currentMileage, Long companyId) {
}
