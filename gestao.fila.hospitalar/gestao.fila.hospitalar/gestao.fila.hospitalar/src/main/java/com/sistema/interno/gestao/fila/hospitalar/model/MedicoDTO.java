package com.sistema.interno.gestao.fila.hospitalar.model;

import jakarta.persistence.*;

@Entity
@Table(name = "medico")
public class MedicoDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_medico")
    private Integer idMedico;

    @Column(name = "nome_medico", nullable = false)
    private String nomeMedico;

    @Column(name = "tipo_medico", nullable = false)
    private String tipoMedico;

    public Integer getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(Integer idMedico) {
        this.idMedico = idMedico;
    }

    public String getNomeMedico() {
        return nomeMedico;
    }

    public void setNomeMedico(String nomeMedico) {
        this.nomeMedico = nomeMedico;
    }

    public String getTipoMedico() {
        return tipoMedico;
    }

    public void setTipoMedico(String tipoMedico) {
        this.tipoMedico = tipoMedico;
    }

}