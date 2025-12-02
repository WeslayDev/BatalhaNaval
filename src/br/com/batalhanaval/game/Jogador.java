package br.com.batalhanaval.game;

import br.com.batalhanaval.navio.Navio;
import java.util.ArrayList;
import java.util.List;


public class Jogador {
    private final String nome;
    private final Tabuleiro tabuleiroProprio;
    private final Tabuleiro tabuleiroOponenteView;
    private final List<Navio> navios = new ArrayList<>();

    public Jogador(String nome, int tamanhoTabuleiro) {
        this.nome = nome;
        this.tabuleiroProprio = new Tabuleiro(tamanhoTabuleiro);
        this.tabuleiroOponenteView = new Tabuleiro(tamanhoTabuleiro);
    }

    public String getNome() { return nome; }
    public Tabuleiro getTabuleiroProprio() { return tabuleiroProprio; }
    public Tabuleiro getTabuleiroOponenteView() { return tabuleiroOponenteView; }
    public List<Navio> getNavios() { return navios; }

    public boolean isAllSunk() {
        for (Navio n : navios) {
            if (!n.isSunk()) return false;
        }
        return true;
    }
}
