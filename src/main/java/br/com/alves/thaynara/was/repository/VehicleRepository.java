package br.com.alves.thaynara.was.repository;

import br.com.alves.thaynara.was.domain.Company;
import br.com.alves.thaynara.was.domain.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle,Long> {

    boolean existsByPlate(String plate);
    boolean existsByRenavam(String renavam);
    List<Vehicle> findAllByCompany(Company company);
}
