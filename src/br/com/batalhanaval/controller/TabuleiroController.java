package br.com.batalhanaval.controller;

import br.com.batalhanaval.game.Posicao;
import br.com.batalhanaval.game.Tabuleiro;
import br.com.batalhanaval.navio.Navio;
import br.com.batalhanaval.game.Jogador;

import java.util.List;


public class TabuleiroController {

    public boolean colocarNavio(Jogador jogador, Navio navio, Posicao inicio, boolean horizontal) {
        Tabuleiro tab = jogador.getTabuleiroProprio();
        int size = tab.getTamanho();
        int r = inicio.getLinha();
        int c = inicio.getColuna();
        for (int i = 0; i < navio.getTamanho(); i++) {
            int rr = r + (horizontal ? 0 : i);
            int cc = c + (horizontal ? i : 0);
            if (!tab.isInside(rr, cc)) return false;
            if (tab.getCell(rr, cc) != Tabuleiro.Cell.VAZIO) return false;
        }
        for (int i = 0; i < navio.getTamanho(); i++) {
            int rr = r + (horizontal ? 0 : i);
            int cc = c + (horizontal ? i : 0);
            tab.setCell(rr, cc, Tabuleiro.Cell.NAVIO);
            navio.addPosicao(new Posicao(rr, cc));
        }
        jogador.getNavios().add(navio);
        return true;
    }


    public String receberDisparo(Jogador alvo, Posicao p) {
        Tabuleiro t = alvo.getTabuleiroProprio();
        if (!t.isInside(p.getLinha(), p.getColuna())) return "Fora do tabuleiro";
        Tabuleiro.Cell cell = t.getCell(p.getLinha(), p.getColuna());
        if (cell == Tabuleiro.Cell.ACERTO || cell == Tabuleiro.Cell.ERRO) {
            return "Posição já atacada";
        }
        if (cell == Tabuleiro.Cell.NAVIO) {
            t.setCell(p.getLinha(), p.getColuna(), Tabuleiro.Cell.ACERTO);
            for (Navio n : alvo.getNavios()) {
                if (n.occupies(p)) {
                    n.registerHit(p);
                    if (n.isSunk()) return "Afundou " + n.getNome();
                    return "Acertou!";
                }
            }
            return "Acertou!";
        } else {
            t.setCell(p.getLinha(), p.getColuna(), Tabuleiro.Cell.ERRO);
            return "Água.";
        }
    }

    public void atualizarVisaoDoAtacante(Jogador atacante, Posicao p, Tabuleiro.Cell resultado) {
        atacante.getTabuleiroOponenteView().setCell(p.getLinha(), p.getColuna(), resultado);
    }
}
