package br.com.alves.thaynara.was.mapper;

import br.com.alves.thaynara.was.domain.Company;
import br.com.alves.thaynara.was.requests.company.CompanyPostBodyRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import br.com.alves.thaynara.was.responses.CompanyBodyResponse;

@Mapper(componentModel = "spring")
public abstract class CompanyMapper {

    public static final CompanyMapper INSTANCE = Mappers.getMapper(CompanyMapper.class);

    public abstract Company toCompany(CompanyPostBodyRequest companyPostBodyRequest);

    public abstract CompanyBodyResponse toCompanyBodyResponse(Company company);

}
