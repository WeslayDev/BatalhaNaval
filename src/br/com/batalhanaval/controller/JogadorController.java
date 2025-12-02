package br.com.batalhanaval.controller;

import br.com.batalhanaval.game.Jogador;
import br.com.batalhanaval.game.Posicao;
import br.com.batalhanaval.navio.Navio;

import java.util.List;

public class JogadorController {
    private final TabuleiroController tabuleiroController;
    private final NavioController navioController;

    public JogadorController(TabuleiroController tc, NavioController nc) {
        this.tabuleiroController = tc;
        this.navioController = nc;
    }

    public List<Navio> getNaviosPadrao(Jogador j) {
        return List.of(
                navioController.createPortaAvioes(),
                navioController.createNavioBatalha(),
                navioController.createCruzador(),
                navioController.createSubmarino(),
                navioController.createDestroyer()
        );
    }

    public boolean placeShip(Jogador jogador, Navio navio, Posicao inicio, boolean horizontal) {
        return tabuleiroController.colocarNavio(jogador, navio, inicio, horizontal);
    }
}
