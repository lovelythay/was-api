package br.com.alves.thaynara.was.service;

import br.com.alves.thaynara.was.exception.DuplicateResourceException;
import br.com.alves.thaynara.was.exception.ResourceNotFoundException;
import br.com.alves.thaynara.was.mapper.CompanyMapper;
import br.com.alves.thaynara.was.repository.CompanyRepository;
import br.com.alves.thaynara.was.requests.company.CompanyPostBodyRequest;
import br.com.alves.thaynara.was.util.DocumentFormatter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import br.com.alves.thaynara.was.responses.CompanyBodyResponse;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyBodyResponse save(CompanyPostBodyRequest companyPostBodyRequest) {

        String cnpjUnformatted = DocumentFormatter.unformat(companyPostBodyRequest.cnpj());

        if (companyRepository.existsByCnpj(cnpjUnformatted)){
            throw new DuplicateResourceException("CNPJ already registered");
        }
        return CompanyMapper.INSTANCE.toCompanyBodyResponse(companyRepository.save(CompanyMapper.INSTANCE.toCompany(companyPostBodyRequest)));
    }

    public List<CompanyBodyResponse> listAll (){
        return this.companyRepository.findAll().stream().map(CompanyMapper.INSTANCE::toCompanyBodyResponse).toList();
    }

    public CompanyBodyResponse findByIdOrThrowResourceNotFoundException(Long id){
        return CompanyMapper.INSTANCE.toCompanyBodyResponse(this.companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found")));
    }
}
