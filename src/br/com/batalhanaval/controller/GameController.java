package br.com.batalhanaval.controller;

import br.com.batalhanaval.game.Jogador;
import br.com.batalhanaval.game.Posicao;
import br.com.batalhanaval.view.TabuleiroView;
import br.com.batalhanaval.view.JogoView;
import br.com.batalhanaval.strategy.Ataque;
import br.com.batalhanaval.strategy.AtaqueManual;
import br.com.batalhanaval.strategy.AtaqueAleatorio;
import br.com.batalhanaval.navio.Navio;

import java.util.List;
import java.util.Scanner;

public class GameController {
    private final Scanner scanner;
    private final TabuleiroController tabuleiroController = new TabuleiroController();
    private final NavioController navioController = new NavioController();

    private Jogador jogador;
    private Jogador cpu;

    private final TabuleiroView tabuleiroView;
    private final JogoView jogoView;
    private Ataque ataqueJogador;
    private Ataque ataqueCPU;

    public GameController(Scanner scanner) {
        this.scanner = scanner;
        this.tabuleiroView = new TabuleiroView();
        this.jogoView = new JogoView(scanner);
    }

    public void setupGame(boolean manualPlacement) {
        int boardSize = 10;
        jogador = new Jogador("Jogador", boardSize);
        cpu = new Jogador("CPU", boardSize);

        JogadorController jc = new JogadorController(tabuleiroController, navioController);
        List<Navio> naviosJogador = jc.getNaviosPadrao(jogador);
        List<Navio> naviosCPU = jc.getNaviosPadrao(cpu);

        if (manualPlacement) {
            jogoView.posicionarNaviosManual(jogador, naviosJogador);
        } else {
            jogoView.posicionarNaviosAuto(jogador, naviosJogador);
        }
        jogoView.posicionarNaviosAuto(cpu, naviosCPU);

        ataqueJogador = new AtaqueManual(scanner);
        ataqueCPU = new AtaqueAleatorio();

        System.out.println("Configuração finalizada. Começando a partida...");
    }

    public void play() {
        boolean jogadorTurn = true;
        while (true) {
            if (jogador.isAllSunk()) {
                System.out.println("CPU venceu!");
                break;
            } else if (cpu.isAllSunk()) {
                System.out.println("Jogador venceu!");
                break;
            }

            if (jogadorTurn) {
                tabuleiroView.printBoards(jogador, cpu);
                Posicao p = ataqueJogador.escolherPosicao(jogador, cpu);
                String res = tabuleiroController.receberDisparo(cpu, p);
                if (res.startsWith("Acertou") || res.startsWith("Afundou")) {
                    tabuleiroController.atualizarVisaoDoAtacante(jogador, p, br.com.batalhanaval.game.Tabuleiro.Cell.ACERTO);
                } else if (res.equals("Água.")) {
                    tabuleiroController.atualizarVisaoDoAtacante(jogador, p, br.com.batalhanaval.game.Tabuleiro.Cell.ERRO);
                }
                System.out.println("Resultado: " + res);
            } else {
                System.out.println("Turno da CPU...");
                Posicao p = ataqueCPU.escolherPosicao(cpu, jogador);
                String res = tabuleiroController.receberDisparo(jogador, p);
                if (res.startsWith("Acertou") || res.startsWith("Afundou")) {
                    tabuleiroController.atualizarVisaoDoAtacante(cpu, p, br.com.batalhanaval.game.Tabuleiro.Cell.ACERTO);
                } else if (res.equals("Água.")) {
                    tabuleiroController.atualizarVisaoDoAtacante(cpu, p, br.com.batalhanaval.game.Tabuleiro.Cell.ERRO);
                }
                System.out.println("CPU atirou em " + (char)('A' + p.getColuna()) + (p.getLinha() + 1) + " -> " + res);
            }

            jogadorTurn = !jogadorTurn;
        }

        tabuleiroView.printBoards(jogador, cpu);
    }
}
