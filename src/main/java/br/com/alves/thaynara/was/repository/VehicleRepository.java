package br.com.alves.thaynara.was.repository;

import br.com.alves.thaynara.was.domain.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle,Long> {

    boolean existsByPlate(String plate);
    boolean existsByRenavam(String renavam);
}
