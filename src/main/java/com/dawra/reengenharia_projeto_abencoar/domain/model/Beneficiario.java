package com.dawra.reengenharia_projeto_abencoar.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="beneficiario")
public class Beneficiario {


    private String matricula;

    private String nome;

    private String cpf;

    private String telefone;

    private String email;

    private String nomeResponsavel;

    private String endereco;

    @Enumerated(EnumType.STRING)
    private Periodo periodo;

    private LocalDate dataAniversario;

    @Enumerated(EnumType.STRING)
    private StatusFinanceiro statusFinanceiro;

    @Enumerated(EnumType.STRING)
    private Unidade unidade;
}
