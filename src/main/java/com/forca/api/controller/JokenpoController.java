package com.forca.api.controller;

import com.forca.api.model.Jogo;
import com.forca.api.model.enums.ModoJogo;
import com.forca.api.model.enums.Opcao;
import com.forca.api.service.JokenpoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/jogos")
public class JokenpoController {

    private final JokenpoService service;

    public JokenpoController(JokenpoService service) {
        this.service = service;
    }

    @PostMapping("/iniciar")
    public ResponseEntity<Jogo> iniciar(@RequestBody PedidoInicio pedido) {
        Jogo jogo = service.iniciarJogo(pedido.nome(), pedido.modo());
        return ResponseEntity.ok(jogo);
    }

    @PostMapping("/{id}/entrar")
    public ResponseEntity<Jogo> entrar(@PathVariable UUID id, @RequestBody PedidoEntrada pedido) {
        Jogo jogo = service.entrarNoJogo(id, pedido.nome());
        return ResponseEntity.ok(jogo);
    }

    @PostMapping("/{id}/jogar")
    public ResponseEntity<Jogo> jogar(@PathVariable UUID id, @RequestBody PedidoJogada pedido) {
        Jogo jogo = service.realizarJogada(id, pedido.nome(), pedido.opcao());
        return ResponseEntity.ok(jogo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jogo> buscar(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarStatus(id));
    }

    public record PedidoInicio(String nome, ModoJogo modo) {}
    public record PedidoEntrada(String nome) {}
    public record PedidoJogada(String nome, Opcao opcao) {}
}