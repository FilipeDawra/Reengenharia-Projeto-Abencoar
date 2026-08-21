package com.dawra.reengenharia_projeto_abencoar.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "beneficiario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Beneficiario {

    @Id
    @NotBlank(message = "A matrícula é obrigatório")
    private String matricula;

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotNull(message = "A data de nascimento é obrigatório")
    private LocalDate dataNascimento;

    @NotBlank(message = "O endereço é obrigatório")
    private String endereco;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "O status financeiro é obrigatório")
    private StatusFinanceiro statusFinanceiro;
}
