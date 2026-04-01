package br.pucpr.processoseletivo.controller;

import br.pucpr.processoseletivo.model.Mensagem;
import br.pucpr.processoseletivo.repository.MensagemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MensagemController {

    private final MensagemRepository repository;

    public MensagemController(MensagemRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/webhook")
    public String receberWebhook(@RequestBody Mensagem mensagem) {
        repository.salvar(mensagem);
        return "Mensagem recebida com sucesso";
    }

    @GetMapping("/mensagens")
    public List<Mensagem> listarMensagens() {
        return repository.listar();
    }
}