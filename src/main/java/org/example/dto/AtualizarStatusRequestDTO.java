package org.example.dto;

import org.example.entity.enums.StatusSolicitacao;

public class AtualizarStatusRequestDTO {

    private StatusSolicitacao novoStatus;
    private String comentario;

    public StatusSolicitacao getNovoStatus() { return novoStatus; }
    public void setNovoStatus(StatusSolicitacao novoStatus) { this.novoStatus = novoStatus; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
}
