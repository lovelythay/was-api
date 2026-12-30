package br.com.alves.thaynara.was.mapper;

import br.com.alves.thaynara.was.domain.Company;
import br.com.alves.thaynara.was.requests.company.CompanyPostBodyRequest;
import br.com.alves.thaynara.was.requests.company.CompanyPutBodyRequest;
import br.com.alves.thaynara.was.util.DocumentFormatter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;
import br.com.alves.thaynara.was.responses.CompanyBodyResponse;

@Mapper(componentModel = "spring")
public abstract class CompanyMapper {

    @Mapping(target = "cnpj", source = "cnpj", qualifiedByName = "unformatDocument")
    public abstract Company toCompany(CompanyPostBodyRequest companyPostBodyRequest);

    @Mapping(target = "cnpj", source = "cnpj", qualifiedByName = "formatDocument")
    public abstract CompanyBodyResponse toCompanyBodyResponse(Company company);

    @Named("formatDocument")
    String formatDocument(String document) {
        return DocumentFormatter.format(document);
    }

    @Named("unformatDocument")
    String unformatDocument(String document) {
        return DocumentFormatter.unformat(document);
    }

    @Mapping(target="cnpj", ignore = true)
    @Mapping(target="id", ignore = true)
    public abstract Company updateCompany(@MappingTarget Company company, CompanyPutBodyRequest companyPutBodyRequest);

}
