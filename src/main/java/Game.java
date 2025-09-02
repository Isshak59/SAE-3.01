package main.java;

import main.java.utils.io;

public class Game {

    public static void main(String[] args) {
        boolean running = true;
        printMenu("ressources/image.csv");
        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4));
        while (running) {
            int choice = io.readInt(possibilitiesList);
            if (choice==1) {
                System.out.println("Vous avez choisi de commencer une nouvelle partie.");
            }
            else if (choice == 2) {
                System.out.println("Vous avez choisi de charger une partie.");
            }
            else if (choice == 3) {
                System.out.println("Vous avez choisi de sauvegarder une partie.");
            }
            else if (choice == 4) {
                System.out.println("Vous avez choisi de quitter.");
            }
            running = false;
        }

    }

    public static void printMenu(String cheminDuFichier) {
        io.clearTerminal();
        io.printCSV(cheminDuFichier);

        io.printLine();
        System.out.println("                      1. Nouvelle Partie");
        System.out.println("                      2. Charger partie");
        System.out.println("                      3. Sauvegarder partie");
        System.out.println("                      4. Quitter");
        io.printLine();

    }
}
