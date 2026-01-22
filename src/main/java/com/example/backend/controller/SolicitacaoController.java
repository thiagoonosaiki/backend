package com.example.backend.controller;

import com.example.backend.service.SolicitacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/solicitacoes")
public class SolicitacaoController {

    private final SolicitacaoService service;

    public SolicitacaoController(SolicitacaoService service) {
        this.service = service;
    }

    @PostMapping("/importar/{codigo}")
    public ResponseEntity<Void> importar(@PathVariable Long codigo) {
        service.importarSolicitacoes();
        return ResponseEntity.ok().build();
    }
}
