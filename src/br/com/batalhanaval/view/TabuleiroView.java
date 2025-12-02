package br.com.batalhanaval.view;

import br.com.batalhanaval.game.Jogador;
import br.com.batalhanaval.game.Tabuleiro;
import br.com.batalhanaval.game.Posicao;

import java.util.List;

public class TabuleiroView {

    public void printBoards(Jogador jogador, Jogador oponente) {
        System.out.println("\nSeu tabuleiro (esquerda)    |   Visão do inimigo (direita)");
        int n = jogador.getTabuleiroProprio().getTamanho();
        // header
        System.out.print("   ");
        for (int c = 0; c < n; c++) System.out.print(" " + (char)('A' + c));
        System.out.print("      ");
        System.out.print("   ");
        for (int c = 0; c < n; c++) System.out.print(" " + (char)('A' + c));
        System.out.println();

        for (int r = 0; r < n; r++) {
            // seu tabuleiro
            System.out.printf("%2d ", r + 1);
            for (int c = 0; c < n; c++) {
                Tabuleiro.Cell cell = jogador.getTabuleiroProprio().getCell(r, c);
                System.out.print(" " + symbol(cell, true));
            }
            System.out.print("      ");
            // visão do inimigo
            System.out.printf("%2d ", r + 1);
            for (int c = 0; c < n; c++) {
                Tabuleiro.Cell cell = jogador.getTabuleiroOponenteView().getCell(r, c);
                System.out.print(" " + symbol(cell, false));
            }
            System.out.println();
        }
        System.out.println();
    }

    private char symbol(Tabuleiro.Cell cell, boolean mostrarNavio) {
        if (cell == null) return '.';
        switch (cell) {
            case VAZIO: return '.';
            case NAVIO: return mostrarNavio ? 'N' : '.';
            case ACERTO: return 'X';
            case ERRO: return 'o';
            default: return '?';
        }
    }
}
