package br.com.batalhanaval.game;

import br.com.batalhanaval.controller.GameController;
import br.com.batalhanaval.view.MenuView;
import java.util.Scanner;


public class Jogo {
    private static Jogo instance;
    private final GameController gameController;
    private final MenuView menuView;
    private final Scanner scanner = new Scanner(System.in);

    private Jogo() {
        this.gameController = new GameController(scanner);
        this.menuView = new MenuView(scanner);
    }

    public static synchronized Jogo getInstance() {
        if (instance == null) {
            instance = new Jogo();
        }
        return instance;
    }

    public void start() {
        menuView.showWelcome();
        boolean exit = false;
        while (!exit) {
            int choice = menuView.showMainMenuAndGetChoice();
            switch (choice) {
                case 1:
                    gameController.setupGame(true);
                    gameController.play();
                    break;
                case 2:
                    gameController.setupGame(false);
                    gameController.play();
                    break;
                case 3:
                    System.out.println("Saindo. Obrigado por jogar!");
                    exit = true;
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
