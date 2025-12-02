package br.com.batalhanaval.strategy;

import br.com.batalhanaval.game.Posicao;
import br.com.batalhanaval.game.Jogador;

import java.util.Scanner;

public class AtaqueManual implements Ataque {
    private final Scanner scanner;

    public AtaqueManual(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Posicao escolherPosicao(Jogador atacante, Jogador alvo) {
        while (true) {
            System.out.print(atacante.getNome() + " - Informe coordenada para atacar (ex: A5): ");
            String line = scanner.nextLine().trim();
            try {
                Posicao p = Posicao.fromString(line);
                return p;
            } catch (Exception e) {
                System.out.println("Coordenada inválida. Tente novamente.");
            }
        }
    }
}
