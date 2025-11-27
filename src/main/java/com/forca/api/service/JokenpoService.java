package com.forca.api.service;


import com.forca.api.exception.JogoNaoEncontradoException;
import com.forca.api.model.Jogo;
import com.forca.api.model.Jogador;
import com.forca.api.model.enums.Resultado;
import com.forca.api.model.enums.ModoJogo;
import com.forca.api.model.enums.Opcao;
import com.forca.api.model.enums.StatusJogo;
import com.forca.api.repository.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Service
public class JokenpoService {
    private final JogoRepository repository;
    private final Random random = new Random();

    public JokenpoService(JogoRepository repository) {
        this.repository = repository;
    }

    public Jogo iniciarJogo(String nomeJogador, ModoJogo modo) {
        Jogo jogo = new Jogo(nomeJogador, modo);

        if (modo == ModoJogo.CPU) {
            jogo.getJogador2().setJogada(gerarJogadaAleatoria());
        }

        return repository.salvar(jogo);
    }

    public Jogo entrarNoJogo(UUID id, String nomeJogador2) {
        Jogo jogo = repository.buscarPorId(id)
                .orElseThrow(() -> new JogoNaoEncontradoException("ID " + id + " não existe no sistema."));

        if (jogo.getModoJogo() == ModoJogo.CPU) {
            throw new IllegalStateException("Não é possível entrar em um jogo contra CPU.");
        }
        if (jogo.getJogador2() != null) {
            throw new IllegalStateException("Este jogo já está cheio.");
        }

        jogo.setJogador2(new Jogador(nomeJogador2));
        return repository.salvar(jogo);
    }

    public Jogo realizarJogada(UUID id, String nomeJogador, Opcao opcao) {
        Jogo jogo = repository.buscarPorId(id)
                .orElseThrow(() -> new JogoNaoEncontradoException("ID " + id + " não existe no sistema."));

        if (jogo.getStatus() == StatusJogo.FINALIZADO) {
            throw new IllegalStateException("O jogo já acabou.");
        }

        boolean isJogador1 = jogo.getJogador1().getNome().equals(nomeJogador);
        boolean isJogador2 = jogo.getJogador2() != null && jogo.getJogador2().getNome().equals(nomeJogador);

        if (!isJogador1 && !isJogador2) {
            throw new IllegalArgumentException("Jogador não pertence a esta partida.");
        }

        if (isJogador1) {
            jogo.getJogador1().setJogada(opcao);
        } else {
            jogo.getJogador2().setJogada(opcao);
        }

        verificarFimDeJogo(jogo);

        return repository.salvar(jogo);
    }

    public Jogo buscarStatus(UUID id) {
        return repository.buscarPorId(id).orElseThrow(() -> new JogoNaoEncontradoException("ID " + id + " não existe no sistema."));
    }



    private void verificarFimDeJogo(Jogo jogo) {

        if (jogo.getJogador1().getJogada() != null &&
                jogo.getJogador2() != null &&
                jogo.getJogador2().getJogada() != null) {

            calcularVencedor(jogo);
            jogo.setStatus(StatusJogo.FINALIZADO);

        } else if (jogo.getJogador1().getJogada() != null ||
                (jogo.getJogador2() != null && jogo.getJogador2().getJogada() != null)) {

            jogo.setStatus(StatusJogo.AGUARDANDO_OPONENTE);
        }
    }

    private void calcularVencedor(Jogo jogo) {
        Opcao j1 = jogo.getJogador1().getJogada();
        Opcao j2 = jogo.getJogador2().getJogada();

        if (j1 == j2) {
            jogo.setResultado(Resultado.EMPATE);
            jogo.setMensagem("Empate! Ambos escolheram " + j1);
        } else if ((j1 == Opcao.PEDRA && j2 == Opcao.TESOURA) ||
                (j1 == Opcao.TESOURA && j2 == Opcao.PAPEL) ||
                (j1 == Opcao.PAPEL && j2 == Opcao.PEDRA)) {
            jogo.setResultado(Resultado.VITORIA_JOGADOR1);
            jogo.setMensagem(j1 + " ganha de " + j2);
        } else {
            jogo.setResultado(Resultado.VITORIA_JOGADOR2);
            jogo.setMensagem(j2 + " ganha de " + j1);
        }
    }

    private Opcao gerarJogadaAleatoria() {
        return Opcao.values()[random.nextInt(Opcao.values().length)];
    }

}
