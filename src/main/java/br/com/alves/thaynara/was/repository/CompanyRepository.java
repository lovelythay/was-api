package br.com.alves.thaynara.was.repository;

import br.com.alves.thaynara.was.domain.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company,Long> {

    boolean existsByCnpj(String cnpj);
}
