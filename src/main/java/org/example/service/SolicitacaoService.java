package org.example.service;

import org.example.entity.Solicitacao;
import org.example.entity.enums.Categoria;
import org.example.entity.enums.StatusSolicitacao;
import org.example.repository.SolicitacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SolicitacaoService {

    private final SolicitacaoRepository repository;

    public SolicitacaoService(SolicitacaoRepository repository) {
        this.repository = repository;
    }

    public String registrarNovaSolicitacao(Categoria categoria, String descricao, String localizacao, boolean isAnonimo) {
        validarDadosObrigatorios(descricao, localizacao);

        String protocoloGerado = gerarProtocoloUnico();
        Solicitacao novaSolicitacao = new Solicitacao(protocoloGerado, categoria, descricao, localizacao, isAnonimo);

        repository.salvar(novaSolicitacao);
        return protocoloGerado;
    }

    public void atualizarStatusDaSolicitacao(String protocolo, StatusSolicitacao novoStatus, String comentarioObrigatorio) {
        Solicitacao solicitacao = repository.buscarPorProtocolo(protocolo);

        if (solicitacao == null) {
            throw new IllegalArgumentException("Protocolo não encontrado.");
        }
        if (comentarioObrigatorio == null || comentarioObrigatorio.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: O comentário do servidor é obrigatório para atualizar o status!");
        }

        solicitacao.setStatus(novoStatus);
        solicitacao.adicionarMovimentacao("Status alterado para " + novoStatus + ". Obs: " + comentarioObrigatorio);
    }

    public Solicitacao buscarPorProtocolo(String protocolo) {
        return repository.buscarPorProtocolo(protocolo);
    }

    public List<Solicitacao> listarTodas() {
        return repository.buscarTodas();
    }

    private void validarDadosObrigatorios(String descricao, String localizacao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("A descrição do problema não pode estar vazia.");
        }
        if (localizacao == null || localizacao.trim().isEmpty()) {
            throw new IllegalArgumentException("A localização deve ser informada.");
        }
    }

    private String gerarProtocoloUnico() {
        String uuid = "" + UUID.randomUUID();
        return "OBS-" + uuid.substring(0, 4).toUpperCase();
    }
}
