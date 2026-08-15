package com.sistema.interno.gestao.fila.hospitalar.service;

import com.sistema.interno.gestao.fila.hospitalar.model.AtendimentoDTO;
import com.sistema.interno.gestao.fila.hospitalar.model.PacienteDTO;
import com.sistema.interno.gestao.fila.hospitalar.repository.AtendimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AtendimentoService {

    @Autowired
    private AtendimentoRepository atendimentoRepository;

    @Autowired
    private PacienteService pacienteService;

    public List<AtendimentoDTO> listarAtendimentosAtivos() {
        return atendimentoRepository.findByEtapasAtendimentoNot("Finalizado");
    }

    public List<AtendimentoDTO> listarFilaTriagem() {
        return atendimentoRepository.findByEtapasAtendimento("Aguardando Triagem");
    }

    public void registrarChegada(Integer idPaciente) {
        PacienteDTO paciente = pacienteService.buscarPacientePorId(idPaciente);

        paciente.setDisponibilidadePaciente("indisponível para triagem");
        pacienteService.salvarPaciente(paciente);

        AtendimentoDTO atendimento = new AtendimentoDTO();
        atendimento.setPaciente(paciente);
        atendimento.setHorarioChegadaAtendimento(LocalDateTime.now());
        atendimento.setEtapasAtendimento("Aguardando Triagem");

        atendimentoRepository.save(atendimento);
    }

    public void realizarTriagem(Integer idAtendimento, String sintomas, String gravidade) {
        AtendimentoDTO atendimento = atendimentoRepository.findByIdAtendimento(idAtendimento);
        atendimento.setSintomasAtendimento(sintomas);
        atendimento.setGravidadeAtendimento(gravidade);
        atendimento.setHorarioAtendimento(LocalDateTime.now());
        atendimento.setEtapasAtendimento("Aguardando Médico");

        atendimentoRepository.save(atendimento);
    }

    public AtendimentoDTO chamarProximoPaciente() {
        List<AtendimentoDTO> fila = atendimentoRepository.buscarFilaPorPrioridadeManchester();
        if (fila != null && !fila.isEmpty()) {
            return fila.get(0);
        }
        return null;
    }

    public void finalizarAtendimento(Integer idAtendimento) {
        AtendimentoDTO atendimento = atendimentoRepository.findByIdAtendimento(idAtendimento);
        atendimento.setEtapasAtendimento("Finalizado");

        PacienteDTO paciente = atendimento.getPaciente();
        paciente.setDisponibilidadePaciente("disponível para triagem");
        pacienteService.salvarPaciente(paciente);

        atendimentoRepository.save(atendimento);
    }

}