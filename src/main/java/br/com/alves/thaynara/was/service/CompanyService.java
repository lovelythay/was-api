package br.com.alves.thaynara.was.service;

import br.com.alves.thaynara.was.domain.Company;
import br.com.alves.thaynara.was.exception.DuplicateResourceException;
import br.com.alves.thaynara.was.exception.ResourceNotFoundException;
import br.com.alves.thaynara.was.mapper.CompanyMapper;
import br.com.alves.thaynara.was.repository.CompanyRepository;
import br.com.alves.thaynara.was.requests.company.CompanyPostBodyRequest;
import br.com.alves.thaynara.was.requests.company.CompanyPutBodyRequest;
import br.com.alves.thaynara.was.util.DocumentFormatter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import br.com.alves.thaynara.was.responses.CompanyBodyResponse;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    public CompanyBodyResponse save(CompanyPostBodyRequest companyPostBodyRequest) {

        String cnpjUnformatted = DocumentFormatter.unformat(companyPostBodyRequest.cnpj());

        if (companyRepository.existsByCnpj(cnpjUnformatted)){
            throw new DuplicateResourceException("CNPJ already registered");
        }


        return companyMapper.toCompanyBodyResponse(companyRepository.save(companyMapper.toCompany(companyPostBodyRequest)));
    }

    public List<CompanyBodyResponse> listAll (){
        return this.companyRepository.findAll().stream().map(companyMapper::toCompanyBodyResponse).toList();
    }

    private Company findByIdOrThrowResourceNotFoundException(Long id){
        return this.companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found"));
    }

    public CompanyBodyResponse findById(Long id){
        return companyMapper.toCompanyBodyResponse(findByIdOrThrowResourceNotFoundException(id));
    }

   public CompanyBodyResponse replace (Long id, CompanyPutBodyRequest companyPutBodyRequest){

       Company company = findByIdOrThrowResourceNotFoundException(id);

       return companyMapper.toCompanyBodyResponse(this.companyRepository.save(companyMapper.updateCompany(company,companyPutBodyRequest)));
    }

    public void delete (Long id){

        Company company = findByIdOrThrowResourceNotFoundException(id);

        this.companyRepository.delete(company);
    }
}
