package com.sistema.interno.gestao.fila.hospitalar.service;

import com.sistema.interno.gestao.fila.hospitalar.model.AtendimentoDTO;
import com.sistema.interno.gestao.fila.hospitalar.model.PacienteDTO;
import com.sistema.interno.gestao.fila.hospitalar.repository.AtendimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AtendimentoService {

    @Autowired
    private AtendimentoRepository atendimentoRepository;
    public List<AtendimentoDTO> listarAtendimentos(){
        return atendimentoRepository.findAll();
    }

    public AtendimentoDTO cadastrarAtendimento(AtendimentoDTO atendimento){
        return atendimentoRepository.save(atendimento);
    }

    public AtendimentoDTO atualizarEtapasAtendimento(AtendimentoDTO atendimento, String novaEtapaAtendimento){

        if(!novaEtapaAtendimento.equalsIgnoreCase("aguardando triagem") && !novaEtapaAtendimento.equalsIgnoreCase("aguardando médico") && !novaEtapaAtendimento.equalsIgnoreCase("finalizado")){
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Erro! etapa de atendimento inválida");
        }

        atendimento.setEtapasAtendimento(novaEtapaAtendimento);
        return atendimentoRepository.save(atendimento);

    }

    public AtendimentoDTO deletarAtendimento(Integer idAtendimento) {
        AtendimentoDTO atendimento = atendimentoRepository.findByIdAtendimento(idAtendimento);

        if (atendimento == null) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Erro! Atendimento não encontrado com o id fornecido");
        }

        atendimentoRepository.deleteById(idAtendimento);

        return atendimento;
    }

}