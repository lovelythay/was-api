package br.com.alves.thaynara.was.enums;

import lombok.Getter;

@Getter
public enum VehicleStatus {
    ACTIVE("Ativo"),
    IN_MAINTENANCE("Em manutenção"),
    INACTIVE("Inativo");

    private final String label;

    VehicleStatus(String label){
        this.label = label;
    }
}
