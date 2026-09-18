package com.dawra.reengenharia_projeto_abencoar.domain.repository;

import com.dawra.reengenharia_projeto_abencoar.domain.model.Beneficiario;
import com.dawra.reengenharia_projeto_abencoar.domain.model.StatusFinanceiro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, String> {

    //SELECT * FROM beneficiario WHERE statusFinanceiro = ?
    List<Beneficiario> findByStatusFinanceiro(StatusFinanceiro status);

    //SELECT * FROM beneficiario WHERE nome = ?
    List<Beneficiario> findByNomeContainingIgnoreCase(String nome);
};

