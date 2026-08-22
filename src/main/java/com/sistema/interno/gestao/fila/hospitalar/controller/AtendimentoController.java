package com.sistema.interno.gestao.fila.hospitalar.controller;

import com.sistema.interno.gestao.fila.hospitalar.model.AtendimentoDTO;
import com.sistema.interno.gestao.fila.hospitalar.model.PacienteDTO;
import com.sistema.interno.gestao.fila.hospitalar.service.AtendimentoService;
import com.sistema.interno.gestao.fila.hospitalar.service.MedicoService;
import com.sistema.interno.gestao.fila.hospitalar.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AtendimentoController {

    @Autowired
    private AtendimentoService atendimentoService;

    @Autowired
    private PacienteService pacienteService;
    
    @Autowired MedicoService medicoService;

    @GetMapping("/")
    public String painelSupervisao(Model model){
        model.addAttribute("atendimentos", atendimentoService.listarAtendimentosAtivos());
        return "painel";
    }

    @GetMapping("/recepcao")
    public String telaRecepcao(Model model) {
        model.addAttribute("pacientes", pacienteService.listarPacientesDisponiveis());
        return "recepcao";
    }

    @PostMapping("/recepcao/novo/paciente")
    public String cadastrarPaciente(PacienteDTO paciente, RedirectAttributes redirectAttributes) {
        try {
            pacienteService.salvarPaciente(paciente);
        } catch (ResponseStatusException e) {
            redirectAttributes.addFlashAttribute("erroCadastro", e.getReason());
            return "redirect:/recepcao";
        }
        return "redirect:/recepcao";
    }

    @PostMapping("/recepcao/gerar/atendimento")
    public String gerarAtendimento(@RequestParam Integer idPaciente) {
        atendimentoService.registrarChegada(idPaciente);
        return "redirect:/recepcao";
    }

    @GetMapping("/triagem")
    public String telaTriagem(Model model) {
        model.addAttribute("filaTriagem", atendimentoService.listarFilaTriagem());
        return "triagem";
    }

    @PostMapping("/triagem/salvar")
    public String salvarTriagem(@RequestParam Integer idAtendimento, @RequestParam String sintomas, @RequestParam String gravidade) {
        atendimentoService.realizarTriagem(idAtendimento, sintomas, gravidade);
        return "redirect:/triagem";
    }

    @GetMapping("/medico")
    public String telaMedico(Model model) {
        AtendimentoDTO proximo = atendimentoService.chamarProximoPaciente();
        model.addAttribute("pacienteAtual", proximo);
        model.addAttribute("medicos", medicoService.listarMedicos());
        return "medico";
    }

    @PostMapping("/medico/finalizar")
    public String finalizarAtendimento(@RequestParam Integer idAtendimento, @RequestParam String conduta, @RequestParam Integer idMedico) {
        atendimentoService.finalizarAtendimento(idAtendimento, conduta, idMedico);
        return "redirect:/medico";
    }
    
}