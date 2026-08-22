package com.sistema.interno.gestao.fila.hospitalar.service;

import com.sistema.interno.gestao.fila.hospitalar.model.AtendimentoDTO;
import com.sistema.interno.gestao.fila.hospitalar.model.MedicoDTO;
import com.sistema.interno.gestao.fila.hospitalar.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public MedicoDTO buscarMedicoPorId(Integer idMedico){
        MedicoDTO medico = medicoRepository.findByIdMedico(idMedico);

        if (medico == null) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(404), "Médico não encontrado");
        }

        return medico;
    }

    public List<MedicoDTO> listarMedicos(){
        return medicoRepository.findAll();
    }

}