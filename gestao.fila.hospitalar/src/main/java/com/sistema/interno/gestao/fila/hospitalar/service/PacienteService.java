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
        return pacienteRepository.findByDisponibilidadePaciente("Disponível para Triagem");
    }

    public PacienteDTO salvarPaciente(PacienteDTO paciente) {

        if (paciente.getIdPaciente() == null) {

            if (paciente.getNomePaciente() != null && !paciente.getNomePaciente().matches("^[\\p{L}\\s]+$")) {
                throw new ResponseStatusException(HttpStatusCode.valueOf(400), "O nome completo deve conter apenas letras e espaços");
            }

            if (pacienteRepository.existsByCpfPaciente(paciente.getCpfPaciente())) {
                throw new ResponseStatusException(HttpStatusCode.valueOf(409), "Este CPF já está cadastrado no sistema");
            }
        }

        if(paciente.getDisponibilidadePaciente() == null) {
            paciente.setDisponibilidadePaciente("Disponível para Triagem");
        }
        return pacienteRepository.save(paciente);
    }
    
}