package br.com.alves.thaynara.was.domain;

import br.com.alves.thaynara.was.enums.VehicleStatus;
import br.com.alves.thaynara.was.enums.VehicleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 7, unique = true, nullable = false)
    private String plate;

    @Column(length = 11, unique = true, nullable = false)
    private String renavam;

    @Column(length = 50, nullable = false)
    private String brand;

    @Column(length = 50, nullable = false)
    private String model;

    @Column(nullable = false)
    private Integer manufactureYear;

    @Column(nullable = false)
    private Integer modelYear;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private VehicleType type;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private VehicleStatus status;

    @Column(nullable = false)
    private Integer currentMileage;

    @ManyToOne()
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
}
