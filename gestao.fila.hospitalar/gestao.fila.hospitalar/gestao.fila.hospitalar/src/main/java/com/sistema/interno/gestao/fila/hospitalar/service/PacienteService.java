package com.sistema.interno.gestao.fila.hospitalar.service;

import com.sistema.interno.gestao.fila.hospitalar.model.PacienteDTO;
import com.sistema.interno.gestao.fila.hospitalar.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;



}
