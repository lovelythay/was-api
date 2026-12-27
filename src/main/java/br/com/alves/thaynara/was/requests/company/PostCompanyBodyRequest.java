package br.com.alves.thaynara.was.requests.company;

public record PostCompanyBodyRequest(String cnpj, String legalName, String tradeName, String municipalRegistration) {
}
