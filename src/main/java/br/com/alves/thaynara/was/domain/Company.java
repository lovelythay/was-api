package br.com.alves.thaynara.was.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 18, nullable = false, unique = true)
    private String cnpj;

    @Column(length = 50, nullable = false)
    private String legalName;

    @Column(length = 50, nullable = false)
    private String tradeName;

    @Column(length = 20, nullable = false)
    private String municipalRegistration;
}
