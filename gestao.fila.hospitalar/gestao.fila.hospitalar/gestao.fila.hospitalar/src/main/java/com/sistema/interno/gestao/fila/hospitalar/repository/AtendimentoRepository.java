package com.sistema.interno.gestao.fila.hospitalar.repository;

import com.sistema.interno.gestao.fila.hospitalar.model.AtendimentoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AtendimentoRepository extends JpaRepository<AtendimentoDTO, Integer> {

    AtendimentoDTO findByIdAtendimento (Integer idAtendimento);

}
