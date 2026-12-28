package br.com.alves.thaynara.was.requests.company;

public record CompanyPostBodyRequest(String cnpj, String legalName, String tradeName, String municipalRegistration) {
}
