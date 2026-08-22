package com.sistema.interno.gestao.fila.hospitalar.repository;

import com.sistema.interno.gestao.fila.hospitalar.model.PacienteDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PacienteRepository extends JpaRepository<PacienteDTO, Integer> {

    PacienteDTO findByIdPaciente (Integer idPaciente);
    List<PacienteDTO> findByDisponibilidadePaciente(String disponibilidade);
    boolean existsByCpfPaciente(String cpfPaciente);

}