package br.com.batalhanaval.view;

import java.util.Scanner;


public class MenuView {
    private final Scanner scanner;

    public MenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void showWelcome() {
        System.out.println("=== Batalha Naval ===");
    }

    public int showMainMenuAndGetChoice() {
        System.out.println("1) Posicionamento manual");
        System.out.println("2) Posicionamento automático");
        System.out.println("3) Sair");
        System.out.print("Escolha (1-3): ");
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (Exception e) {
            return -1;
        }
    }
}
