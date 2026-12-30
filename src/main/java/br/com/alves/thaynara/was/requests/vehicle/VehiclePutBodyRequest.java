package br.com.alves.thaynara.was.requests.vehicle;

import br.com.alves.thaynara.was.enums.VehicleStatus;
import br.com.alves.thaynara.was.enums.VehicleType;

public record VehiclePutBodyRequest(String brand, String model,
                                    Integer manufactureYear, Integer modelYear) {}
