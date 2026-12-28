package br.com.alves.thaynara.was.controller;

import br.com.alves.thaynara.was.domain.Company;
import br.com.alves.thaynara.was.requests.company.CompanyPostBodyRequest;
import br.com.alves.thaynara.was.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import responses.CompanyBodyResponse;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping
    public ResponseEntity<CompanyBodyResponse> save (@RequestBody CompanyPostBodyRequest companyPostBodyRequest){
        return ResponseEntity.ok(companyService.save(companyPostBodyRequest));
    }

    @GetMapping
    public ResponseEntity<List<CompanyBodyResponse>> list (){
        return ResponseEntity.ok(companyService.listAll());
    }

}
