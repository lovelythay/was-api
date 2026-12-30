package br.com.alves.thaynara.was.requests.vehicle;

import br.com.alves.thaynara.was.enums.VehicleStatus;

public record VehicleStatusPatchBodyRequest(VehicleStatus status) {
}
