package br.com.batalhanaval.game;

import java.util.Arrays;

public class Tabuleiro {
    public enum Cell { VAZIO, NAVIO, ACERTO, ERRO }

    private final int tamanho;
    private final Cell[][] grid;

    public Tabuleiro(int tamanho) {
        this.tamanho = tamanho;
        this.grid = new Cell[tamanho][tamanho];
        for (Cell[] row : grid) Arrays.fill(row, Cell.VAZIO);
    }

    public int getTamanho() {
        return tamanho;
    }

    public Cell getCell(int linha, int coluna) {
        return grid[linha][coluna];
    }

    public void setCell(int linha, int coluna, Cell value) {
        grid[linha][coluna] = value;
    }

    public boolean isInside(int linha, int coluna) {
        return linha >= 0 && linha < tamanho && coluna >= 0 && coluna < tamanho;
    }
}
