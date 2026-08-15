package com.sistema.interno.gestao.fila.hospitalar.repository;

import com.sistema.interno.gestao.fila.hospitalar.model.PacienteDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends JpaRepository<PacienteDTO, Integer> {

    PacienteDTO findByIdPaciente (Integer idPaciente);

}
