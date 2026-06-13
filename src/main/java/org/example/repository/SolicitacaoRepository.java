package org.example.repository;

import org.example.entity.Solicitacao;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class SolicitacaoRepository {

    private final List<Solicitacao> bancoDeDadosEmMemoria = new ArrayList<>();

    public void salvar(Solicitacao solicitacao) {
        bancoDeDadosEmMemoria.add(solicitacao);
    }

    public List<Solicitacao> buscarTodas() {
        return bancoDeDadosEmMemoria;
    }

    public Solicitacao buscarPorProtocolo(String protocolo) {
        for (Solicitacao solicitacao : bancoDeDadosEmMemoria) {
            if (solicitacao.getProtocolo().equals(protocolo)) {
                return solicitacao;
            }
        }
        return null;
    }
}
