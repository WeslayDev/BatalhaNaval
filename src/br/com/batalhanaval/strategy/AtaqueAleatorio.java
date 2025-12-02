package br.com.batalhanaval.strategy;

import br.com.batalhanaval.game.Posicao;
import br.com.batalhanaval.game.Jogador;

import java.util.Random;


public class AtaqueAleatorio implements Ataque {
    private final Random rnd = new Random();

    @Override
    public Posicao escolherPosicao(Jogador atacante, Jogador alvo) {
        int size = alvo.getTabuleiroProprio().getTamanho();
        while (true) {
            int l = rnd.nextInt(size);
            int c = rnd.nextInt(size);
            Posicao p = new Posicao(l, c);
            if (atacante.getTabuleiroOponenteView().getCell(l, c) == br.com.batalhanaval.game.Tabuleiro.Cell.VAZIO) {
                return p;
            }
            // caso contrário continua tentando
        }
    }
}
