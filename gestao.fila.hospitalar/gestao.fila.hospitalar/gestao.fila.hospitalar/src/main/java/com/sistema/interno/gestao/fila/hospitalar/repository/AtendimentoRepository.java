package com.sistema.interno.gestao.fila.hospitalar.repository;

import com.sistema.interno.gestao.fila.hospitalar.model.AtendimentoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // IMPORT FALTANTE ADICIONADO AQUI
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AtendimentoRepository extends JpaRepository<AtendimentoDTO, Integer> {

    AtendimentoDTO findByIdAtendimento (Integer idAtendimento);

    List<AtendimentoDTO> findByEtapasAtendimento(String etapasAtendimento);

    List<AtendimentoDTO> findByEtapasAtendimentoNot(String etapasAtendimento);

    @Query("SELECT a FROM AtendimentoDTO a WHERE a.etapasAtendimento = 'Aguardando Médico' " +
            "ORDER BY CASE a.gravidadeAtendimento " +
            "WHEN 'Vermelho' THEN 1 " +
            "WHEN 'Laranja' THEN 2 " +
            "WHEN 'Amarelo' THEN 3 " +
            "WHEN 'Verde' THEN 4 " +
            "WHEN 'Azul' THEN 5 ELSE 6 END ASC, " +
            "a.horarioAtendimento ASC")
    List<AtendimentoDTO> buscarFilaPorPrioridadeManchester();

}