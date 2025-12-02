package br.com.batalhanaval.game;


public class Posicao {
    private final int linha;
    private final int coluna;

    public Posicao(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;
    }

    public int getLinha() { return linha; }
    public int getColuna() { return coluna; }

    public static Posicao fromString(String s) {
        s = s.trim().toUpperCase();
        if (s.length() < 2) throw new IllegalArgumentException("Formato inválido");
        char letra = s.charAt(0);
        int coluna = letra - 'A';
        int linha;
        try {
            linha = Integer.parseInt(s.substring(1)) - 1;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Formato inválido");
        }
        return new Posicao(linha, coluna);
    }

    @Override
    public String toString() {
        return "(" + linha + "," + coluna + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Posicao)) return false;
        Posicao p = (Posicao) o;
        return p.linha == linha && p.coluna == coluna;
    }

    @Override
    public int hashCode() {
        return linha * 31 + coluna;
    }
}
