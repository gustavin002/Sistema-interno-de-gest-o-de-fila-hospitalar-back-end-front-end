package com.sistema.interno.gestao.fila.hospitalar.repository;

import com.sistema.interno.gestao.fila.hospitalar.model.AtendimentoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AtendimentoRepository extends JpaRepository<AtendimentoDTO, Integer> {

    AtendimentoDTO findByIdAtendimento(Integer idAtendimento);

    List<AtendimentoDTO> findByEtapasAtendimento(String etapasAtendimento);
    
    List<AtendimentoDTO> findByEtapasAtendimentoNot(String etapasAtendimento);

    @Query(value = "SELECT * FROM atendimento a " +
            "WHERE a.etapas_atendimento = 'Aguardando Médico' " +
            "ORDER BY CASE a.gravidade_atendimento " +
            "WHEN 'Vermelho' THEN 1 " +
            "WHEN 'Laranja' THEN 2 " +
            "WHEN 'Amarelo' THEN 3 " +
            "WHEN 'Verde' THEN 4 " +
            "WHEN 'Azul' THEN 5 ELSE 6 END ASC, " +
            "a.horario_chegada_atendimento ASC " +
            "LIMIT 1", nativeQuery = true)
    AtendimentoDTO buscarProximoPacienteFila();
    
}