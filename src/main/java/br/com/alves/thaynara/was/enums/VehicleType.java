package br.com.alves.thaynara.was.enums;

import lombok.Getter;

@Getter
public enum VehicleType {
    KOMBI("Kombi"),
    VAN("Van"),
    MINIBUS("Micro-ônibus"),
    BUS("Ônibus");

    private final String label;

    VehicleType(String label){
        this.label = label;
    }

}
