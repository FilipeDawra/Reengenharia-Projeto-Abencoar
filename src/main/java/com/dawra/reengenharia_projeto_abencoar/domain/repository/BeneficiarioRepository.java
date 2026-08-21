package com.dawra.reengenharia_projeto_abencoar.domain.repository;

import com.dawra.reengenharia_projeto_abencoar.domain.model.Beneficiario;
import com.dawra.reengenharia_projeto_abencoar.domain.model.StatusFinanceiro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, String> {

    //O spring gera automaticamente SELECT * FROM beneficiario WHERE status_finaceiro = ?
    List<StatusFinanceiro> findByStatuFinanceiro(StatusFinanceiro status);

    //O spring gera automaticamente SELECT * FROM beneficiario WHERE nome LIKE %?%
    List<Beneficiario> findByNomeContaingIgnoreCase(String nome);

}
