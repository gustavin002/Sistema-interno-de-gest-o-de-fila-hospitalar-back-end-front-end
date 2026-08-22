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

    @Column(name = "horario_chegada_atendimento", nullable = false)
    private LocalDateTime horarioChegadaAtendimento;
    
    @Column(name = "horario_atendimento")
    private LocalDateTime horarioAtendimento;
    
    @Column(name = "sintomas_atendimento")
    private String sintomasAtendimento;

    @Column(name = "etapas_atendimento", nullable = false)
    private String etapasAtendimento;

    @Column(name = "gravidade_atendimento")
    private String gravidadeAtendimento;

    @Column(name = "conduta_medica")
    private String condutaMedica;    

    @ManyToOne
    @JoinColumn(name = "id_paciente", nullable = false)
    private PacienteDTO paciente;

    @ManyToOne
    @JoinColumn(name = "id_medico")
    private MedicoDTO medico;

    public Integer getIdAtendimento() {
        return idAtendimento;
    }

    public void setIdAtendimento(Integer idAtendimento) {
        this.idAtendimento = idAtendimento;
    }

    public LocalDateTime getHorarioChegadaAtendimento() {
        return horarioChegadaAtendimento;
    }

    public void setHorarioChegadaAtendimento(LocalDateTime horarioChegadaAtendimento) {
        this.horarioChegadaAtendimento = horarioChegadaAtendimento;
    }
    
    public LocalDateTime getHorarioAtendimento() {
        return horarioAtendimento;
    }

    public void setHorarioAtendimento(LocalDateTime horarioAtendimento) {
        this.horarioAtendimento = horarioAtendimento;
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

    public String getCondutaMedica() {
        return condutaMedica;
    }

    public void setCondutaMedica(String condutaMedica) {
        this.condutaMedica = condutaMedica;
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