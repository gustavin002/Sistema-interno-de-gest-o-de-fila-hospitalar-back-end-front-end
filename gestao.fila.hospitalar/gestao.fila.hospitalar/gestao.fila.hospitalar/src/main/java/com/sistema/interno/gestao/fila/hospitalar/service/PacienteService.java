package com.sistema.interno.gestao.fila.hospitalar.service;

import com.sistema.interno.gestao.fila.hospitalar.model.PacienteDTO;
import com.sistema.interno.gestao.fila.hospitalar.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public PacienteDTO buscarPacientePorId(Integer idPaciente){
        PacienteDTO paciente = pacienteRepository.findByIdPaciente(idPaciente);

        if(paciente == null){
            throw new ResponseStatusException(HttpStatusCode.valueOf(404), "Paciente não encontrado");
        }
        return paciente;
    }

    public List<PacienteDTO> listarPacientesDisponiveis() {
        return pacienteRepository.findByDisponibilidadePaciente("disponível para triagem");
    }

    public PacienteDTO salvarPaciente(PacienteDTO paciente) {
        if(paciente.getDisponibilidadePaciente() == null) {
            paciente.setDisponibilidadePaciente("disponível para triagem");
        }
        return pacienteRepository.save(paciente);
    }
}