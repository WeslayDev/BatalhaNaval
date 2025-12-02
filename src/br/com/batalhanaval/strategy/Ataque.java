package br.com.batalhanaval.strategy;

import br.com.batalhanaval.game.Posicao;
import br.com.batalhanaval.game.Jogador;

public interface Ataque {
    Posicao escolherPosicao(Jogador atacante, Jogador alvo);
}
