package br.com.alves.thaynara.was.controller;

import br.com.alves.thaynara.was.requests.company.CompanyPostBodyRequest;
import br.com.alves.thaynara.was.requests.company.CompanyPutBodyRequest;
import br.com.alves.thaynara.was.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.alves.thaynara.was.responses.CompanyBodyResponse;

import java.util.List;

@RestController
@RequestMapping("/api/v1/companies")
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

    @GetMapping("/{id}")
    public ResponseEntity<CompanyBodyResponse> findById (@PathVariable Long id){
        return ResponseEntity.ok(companyService.findById(id));
    }

   @PutMapping("/{id}")
    public ResponseEntity<CompanyBodyResponse> replace (@PathVariable Long id, @RequestBody CompanyPutBodyRequest
            companyPutBodyRequest){
        return ResponseEntity.ok(companyService.replace(id, companyPutBodyRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id){
        companyService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
