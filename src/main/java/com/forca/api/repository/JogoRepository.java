package com.forca.api.repository;

import com.forca.api.model.Jogo;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class JogoRepository {
    private final Map<UUID, Jogo> bancoDeDadosEmMemoria = new ConcurrentHashMap<>();

    public Jogo salvar(Jogo jogo) {
        bancoDeDadosEmMemoria.put(jogo.getId(), jogo);
        return jogo;
    }

    public Optional<Jogo> buscarPorId(UUID id) {
        return Optional.ofNullable(bancoDeDadosEmMemoria.get(id));
    }

    public void deletar(UUID id) {
        bancoDeDadosEmMemoria.remove(id);
    }
}
