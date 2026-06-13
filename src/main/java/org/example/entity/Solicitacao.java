package org.example.entity;

import org.example.entity.enums.Categoria;
import org.example.entity.enums.Prioridade;
import org.example.entity.enums.StatusSolicitacao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Solicitacao {
    private String protocolo;
    private Categoria categoria;
    private String descricao;
    private String localizacao;
    private StatusSolicitacao status;
    private Prioridade prioridade;
    private boolean isAnonimo;
    private LocalDateTime dataCriacao;
    private List<String> historicoMovimentacoes;

    public Solicitacao(String protocolo, Categoria categoria, String descricao, String localizacao, boolean isAnonimo) {
        this.protocolo = protocolo;
        this.categoria = categoria;
        this.descricao = descricao;
        this.localizacao = localizacao;
        this.isAnonimo = isAnonimo;

        this.status = StatusSolicitacao.ABERTO;
        this.prioridade = Prioridade.MEDIA;
        this.dataCriacao = LocalDateTime.now();
        this.historicoMovimentacoes = new ArrayList<>();
        this.adicionarMovimentacao("Solicitação aberta pelo cidadão.");
    }

    public void adicionarMovimentacao(String detalhe) {
        String registro = this.dataCriacao + " - " + detalhe;
        this.historicoMovimentacoes.add(registro);
    }

    public String getProtocolo() { return protocolo; }
    public Categoria getCategoria() { return categoria; }
    public String getDescricao() { return descricao; }
    public String getLocalizacao() { return localizacao; }
    public StatusSolicitacao getStatus() { return status; }
    public Prioridade getPrioridade() { return prioridade; }
    public boolean isAnonimo() { return isAnonimo; }
    public List<String> getHistoricoMovimentacoes() { return historicoMovimentacoes; }

    public void setStatus(StatusSolicitacao status) { this.status = status; }
    public void setPrioridade(Prioridade prioridade) { this.prioridade = prioridade; }
}