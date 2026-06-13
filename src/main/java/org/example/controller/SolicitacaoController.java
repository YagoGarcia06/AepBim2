package org.example.controller;

import org.example.dto.AtualizarStatusRequestDTO;
import org.example.dto.SolicitacaoRequestDTO;
import org.example.dto.SolicitacaoResponseDTO;
import org.example.entity.Solicitacao;
import org.example.service.SolicitacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/solicitacoes")
public class SolicitacaoController {

    private final SolicitacaoService service;

    public SolicitacaoController(SolicitacaoService service) {
        this.service = service;
    }

    // POST /solicitacoes
    // Cidadão registra uma nova solicitação
    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody SolicitacaoRequestDTO request) {
        try {
            String protocolo = service.registrarNovaSolicitacao(
                    request.getCategoria(),
                    request.getDescricao(),
                    request.getLocalizacao(),
                    request.isAnonimo()
            );
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(Map.of("protocolo", protocolo, "mensagem", "Solicitação registrada com sucesso!"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("erro", e.getMessage()));
        }
    }

    // GET /solicitacoes/{protocolo}
    // Cidadão acompanha a solicitação pelo protocolo
    @GetMapping("/{protocolo}")
    public ResponseEntity<?> buscarPorProtocolo(@PathVariable String protocolo) {
        Solicitacao solicitacao = service.buscarPorProtocolo(protocolo);

        if (solicitacao == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("erro", "Protocolo não encontrado. Verifique se digitou corretamente."));
        }

        return ResponseEntity.ok(new SolicitacaoResponseDTO(solicitacao));
    }

    // GET /solicitacoes
    // Admin lista todas as solicitações (painel administrativo)
    @GetMapping
    public ResponseEntity<List<SolicitacaoResponseDTO>> listarTodas() {
        List<SolicitacaoResponseDTO> lista = service.listarTodas()
                .stream()
                .map(SolicitacaoResponseDTO::new)
                .toList();

        return ResponseEntity.ok(lista);
    }

    // PUT /solicitacoes/{protocolo}/status
    // Admin atualiza o status de uma solicitação
    @PutMapping("/{protocolo}/status")
    public ResponseEntity<?> atualizarStatus(
            @PathVariable String protocolo,
            @RequestBody AtualizarStatusRequestDTO request) {
        try {
            service.atualizarStatusDaSolicitacao(
                    protocolo,
                    request.getNovoStatus(),
                    request.getComentario()
            );
            return ResponseEntity.ok(Map.of("mensagem", "Status atualizado com sucesso!"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("erro", e.getMessage()));
        }
    }
}
