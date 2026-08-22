package com.sistema.interno.gestao.fila.hospitalar.service;

import com.sistema.interno.gestao.fila.hospitalar.model.AtendimentoDTO;
import com.sistema.interno.gestao.fila.hospitalar.model.MedicoDTO;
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
    
    @Autowired 
    private MedicoService medicoService;

    public List<AtendimentoDTO> listarAtendimentosAtivos() {
        return atendimentoRepository.findByEtapasAtendimentoNot("Finalizado");
    }

    public List<AtendimentoDTO> listarFilaTriagem() {
        return atendimentoRepository.findByEtapasAtendimento("Aguardando Triagem");
    }

    public void registrarChegada(Integer idPaciente) {
        PacienteDTO paciente = pacienteService.buscarPacientePorId(idPaciente);

        paciente.setDisponibilidadePaciente("Indisponível para Triagem");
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
        AtendimentoDTO proximoPaciente = atendimentoRepository.buscarProximoPacienteFila();
        if (proximoPaciente != null) {
            return proximoPaciente;
        } else {
            return null;
        }
    }

    public void finalizarAtendimento(Integer idAtendimento, String conduta, Integer idMedico) {
        AtendimentoDTO atendimento = atendimentoRepository.findByIdAtendimento(idAtendimento);

        MedicoDTO medico = medicoService.buscarMedicoPorId(idMedico);
        atendimento.setMedico(medico);
        atendimento.setCondutaMedica(conduta);
        atendimento.setEtapasAtendimento("Finalizado");

        PacienteDTO paciente = atendimento.getPaciente();
        paciente.setDisponibilidadePaciente("Disponível para Triagem");
        pacienteService.salvarPaciente(paciente);

        atendimentoRepository.save(atendimento);
    }

}