package com.sistema.interno.gestao.fila.hospitalar.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "atendimento")
public class AtendimentoDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_atendimento")
    private Integer idAtendimento;

    @Column(name = "horario_triagem_atendimento", nullable = false)
    private LocalDateTime horarioTriagemAtendimento;

    @Column(name = "sintomas_atendimento", nullable = false)
    private String sintomasAtendimento;

    @Column(name = "etapas_atendimento", nullable = false)
    private String etapasAtendimento;

    @Column(name = "gravidade_atendimento", nullable = false)
    private String gravidadeAtendimento;

    @Column(name = "horario_atendimento", nullable = false)
    private LocalDateTime horarioAtendimento;

    @ManyToOne
    @JoinColumn(name = "id_paciente", nullable = false)
    private PacienteDTO paciente;

    @ManyToOne
    @JoinColumn(name = "id_medico", nullable = false)
    private MedicoDTO medico;

    public Integer getIdAtendimento() {
        return idAtendimento;
    }

    public void setIdAtendimento(Integer idAtendimento) {
        this.idAtendimento = idAtendimento;
    }

    public LocalDateTime getHorarioTriagemAtendimento() {
        return horarioTriagemAtendimento;
    }

    public void setHorarioTriagemAtendimento(LocalDateTime horarioTriagemAtendimento) {
        this.horarioTriagemAtendimento = horarioTriagemAtendimento;
    }

    public String getSintomasAtendimento() {
        return sintomasAtendimento;
    }

    public void setSintomasAtendimento(String sintomasAtendimento) {
        this.sintomasAtendimento = sintomasAtendimento;
    }

    public String getEtapasAtendimento() {
        return etapasAtendimento;
    }

    public void setEtapasAtendimento(String etapasAtendimento) {
        this.etapasAtendimento = etapasAtendimento;
    }

    public String getGravidadeAtendimento() {
        return gravidadeAtendimento;
    }

    public void setGravidadeAtendimento(String gravidadeAtendimento) {
        this.gravidadeAtendimento = gravidadeAtendimento;
    }

    public LocalDateTime getHorarioAtendimento() {
        return horarioAtendimento;
    }

    public void setHorarioAtendimento(LocalDateTime horarioAtendimento) {
        this.horarioAtendimento = horarioAtendimento;
    }
    public PacienteDTO getPaciente() {
        return paciente;
    }

    public void setPaciente(PacienteDTO paciente) {
        this.paciente = paciente;
    }

    public MedicoDTO getMedico() {
        return medico;
    }

    public void setMedico(MedicoDTO medico) {
        this.medico = medico;
    }

}
