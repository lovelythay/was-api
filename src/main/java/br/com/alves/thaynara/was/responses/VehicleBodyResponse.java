package br.com.alves.thaynara.was.responses;

import br.com.alves.thaynara.was.domain.Company;
import br.com.alves.thaynara.was.enums.VehicleStatus;
import br.com.alves.thaynara.was.enums.VehicleType;

public record VehicleBodyResponse(Long id, String plate, String renavam, String brand, String model,
                                  Integer manufactureYear, Integer modelYear, VehicleType type, VehicleStatus status,
                                  Integer currentMileage, Long companyId) {}
