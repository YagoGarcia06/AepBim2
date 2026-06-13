package org.example.dto;

import org.example.entity.Solicitacao;
import org.example.entity.enums.Categoria;
import org.example.entity.enums.Prioridade;
import org.example.entity.enums.StatusSolicitacao;

import java.util.List;

public class SolicitacaoResponseDTO {

    private String protocolo;
    private Categoria categoria;
    private String localizacao;
    private StatusSolicitacao status;
    private Prioridade prioridade;
    private List<String> historicoMovimentacoes;

    // Construtor que converte Solicitacao -> DTO (esconde campos sensíveis como descricao se anonimo)
    public SolicitacaoResponseDTO(Solicitacao solicitacao) {
        this.protocolo = solicitacao.getProtocolo();
        this.categoria = solicitacao.getCategoria();
        this.localizacao = solicitacao.getLocalizacao();
        this.status = solicitacao.getStatus();
        this.prioridade = solicitacao.getPrioridade();
        this.historicoMovimentacoes = solicitacao.getHistoricoMovimentacoes();
    }

    public String getProtocolo() { return protocolo; }
    public Categoria getCategoria() { return categoria; }
    public String getLocalizacao() { return localizacao; }
    public StatusSolicitacao getStatus() { return status; }
    public Prioridade getPrioridade() { return prioridade; }
    public List<String> getHistoricoMovimentacoes() { return historicoMovimentacoes; }
}
