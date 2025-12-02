package br.com.batalhanaval.navio;

import br.com.batalhanaval.game.Posicao;
import java.util.ArrayList;
import java.util.List;


public class Navio implements Cloneable {
    private final String nome;
    private final int tamanho;
    private final List<Posicao> posicoes = new ArrayList<>();
    private final boolean[] acertos;

    public Navio(String nome, int tamanho) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.acertos = new boolean[tamanho];
    }

    public String getNome() { return nome; }
    public int getTamanho() { return tamanho; }

    public List<Posicao> getPosicoes() { return posicoes; }

    public void addPosicao(Posicao p) {
        if (posicoes.size() < tamanho) posicoes.add(p);
    }

    public boolean occupies(Posicao p) {
        return posicoes.contains(p);
    }

    public void registerHit(Posicao p) {
        for (int i = 0; i < posicoes.size(); i++) {
            if (posicoes.get(i).equals(p)) {
                acertos[i] = true;
            }
        }
    }

    public boolean isSunk() {
        for (int i = 0; i < tamanho; i++) {
            if (i >= posicoes.size()) return false;
            if (!acertos[i]) return false;
        }
        return true;
    }

    @Override
    public Navio clone() {
        try {
            Navio cloned = (Navio) super.clone();
            // deep clone positions list
            List<Posicao> newPositions = new ArrayList<>(this.posicoes);
            cloned.getPosicoes().clear();
            cloned.getPosicoes().addAll(newPositions);
            System.arraycopy(this.acertos, 0, cloned.acertos, 0, this.acertos.length);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return nome + " (" + tamanho + ")";
    }
}
