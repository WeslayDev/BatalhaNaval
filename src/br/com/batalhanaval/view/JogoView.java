package br.com.batalhanaval.view;

import br.com.batalhanaval.controller.TabuleiroController;
import br.com.batalhanaval.game.Jogador;
import br.com.batalhanaval.game.Posicao;
import br.com.batalhanaval.navio.Navio;

import java.util.List;
import java.util.Random;
import java.util.Scanner;


public class JogoView {
    private final Scanner scanner;
    private final TabuleiroController tabuleiroController = new TabuleiroController();
    private final Random rnd = new Random();

    public JogoView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void posicionarNaviosManual(Jogador jogador, List<Navio> navios) {
        System.out.println("Posicionamento manual para " + jogador.getNome());
        for (Navio n : navios) {
            boolean placed = false;
            while (!placed) {
                System.out.println("Coloque o navio: " + n.getNome() + " (tamanho " + n.getTamanho() + ")");
                System.out.print("Informe posição inicial (ex: A1): ");
                String pos = scanner.nextLine().trim();
                System.out.print("Informe orientação H (horizontal) ou V (vertical): ");
                String ori = scanner.nextLine().trim().toUpperCase();
                try {
                    Posicao p = Posicao.fromString(pos);
                    boolean horizontal = "H".equals(ori);
                    placed = tabuleiroController.colocarNavio(jogador, n, p, horizontal);
                    if (!placed) System.out.println("Não foi possível posicionar. Tente outra posição/orientação.");
                } catch (Exception e) {
                    System.out.println("Entrada inválida. Tente novamente.");
                }
            }
            System.out.println("Navio posicionado.\n");
        }
    }

    public void posicionarNaviosAuto(Jogador jogador, List<Navio> navios) {
        System.out.println("Posicionamento automático: " + jogador.getNome());
        for (Navio n : navios) {
            boolean placed = false;
            while (!placed) {
                int linha = rnd.nextInt(jogador.getTabuleiroProprio().getTamanho());
                int coluna = rnd.nextInt(jogador.getTabuleiroProprio().getTamanho());
                Posicao p = new Posicao(linha, coluna);
                boolean horizontal = rnd.nextBoolean();
                placed = tabuleiroController.colocarNavio(jogador, n, p, horizontal);
            }
        }
        System.out.println("Posicionamento concluído para " + jogador.getNome());
    }
}
