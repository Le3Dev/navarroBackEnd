package br.pucpr.processoseletivo.repository;

import br.pucpr.processoseletivo.model.Mensagem;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class MensagemRepository {

    private final List<Mensagem> mensagens = new ArrayList<>();

    public void salvar(Mensagem mensagem) {
        mensagens.add(mensagem);
    }

    public List<Mensagem> listar() {
        return mensagens;
    }
}