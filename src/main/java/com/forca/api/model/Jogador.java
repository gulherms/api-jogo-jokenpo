package com.forca.api.model;

import com.forca.api.model.enums.Opcao;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Jogador {
    private String nome;
    private Opcao jogada;

    public Jogador(String nome) {
        this.nome = nome;
    }
}
