package com.sistema.interno.gestao.fila.hospitalar.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "paciente")
public class PacienteDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_paciente")
    private Integer idPaciente;

    @Column(name = "nome_paciente", nullable = false)
    private String nomePaciente;

    @Column(name = "cpf_paciente", nullable = false, unique = true)
    private String cpfPaciente;

    @Column(name = "data_nascimento_paciente", nullable = false)
    private LocalDate dataNascimentoPaciente;

    @Column(name = "disponibilidade_paciente", nullable = false)
    private String disponibilidadePaciente = "disponível para triagem";

    public Integer getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(Integer idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public String getCpfPaciente() {
        return cpfPaciente;
    }

    public void setCpfPaciente(String cpfPaciente) {
        this.cpfPaciente = cpfPaciente;
    }

    public LocalDate getDataNascimentoPaciente() {
        return dataNascimentoPaciente;
    }

    public void setDataNascimentoPaciente(LocalDate dataNascimentoPaciente) {
        this.dataNascimentoPaciente = dataNascimentoPaciente;
    }

    public String getDisponibilidadePaciente() {
        return disponibilidadePaciente;
    }

    public void setDisponibilidadePaciente(String disponibilidadePaciente) {
        this.disponibilidadePaciente = disponibilidadePaciente;
    }

}