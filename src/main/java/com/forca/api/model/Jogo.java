package com.forca.api.model;

import com.forca.api.model.enums.ModoJogo;
import com.forca.api.model.enums.Resultado;
import com.forca.api.model.enums.StatusJogo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Jogo {
    private UUID id;
    private ModoJogo modoJogo;
    private StatusJogo status;
    private Resultado resultado;
    private Jogador jogador1;
    private Jogador jogador2;
    private String mensagem;


    public Jogo(String nomeJogador1, ModoJogo modo) {
        this.id = UUID.randomUUID();
        this.modoJogo = modo;
        this.status = StatusJogo.INICIADO;
        this.resultado = Resultado.AGUARDANDO;
        this.jogador1 = new Jogador(nomeJogador1);

        if (modo == ModoJogo.CPU) {
            this.jogador2 = new Jogador("CPU");
        } else {
            this.jogador2 = null;
        }
    }
}