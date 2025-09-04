package main.java;

import main.java.ennemies.*;
import main.java.errors.NoSaveFoundException;
import main.java.person.Boss;
import main.java.person.Enemy;
import main.java.person.Stats;
import main.java.utils.Saves;
import main.java.utils.io;
import main.java.person.Spell;
import main.java.person.SpellType;
import main.java.utils.Couleur;
import sun.misc.Signal;
import sun.misc.SignalHandler;

public class Main {
    private static Boss currentPlayer;

    public static void main(String[] args) {
        boolean running = true;
        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4, 5));

        // Boss testPerson = new Boss("TestBoss", 100, 1, new Stats(4, 100, 5, 0.1,
        // 0.5));

        try {
            Signal.handle(new Signal("INT"), new IgnoreHandler()); // Ignore Ctrl+C
            Signal.handle(new Signal("TSTP"), new IgnoreHandler()); // Ignore Ctrl+Z
        } catch (IllegalArgumentException e) {
            System.err.println("Signal handling not supported on this platform.");
        }

        while (running) {
            printMenu("ressources/image.csv");

            int choice = io.readInt(possibilitiesList);

            switch (choice) {
                case 1:
                    io.clearTerminal();
                    Couleur.printBleu("Vous avez choisi de commencer une nouvelle partie");
                    try {
                        Thread.sleep(1000);
                    } catch (Exception e) {
                        System.err.println(e);
                    }
                    io.clearTerminal();

                    Story.afficheStory();
                    System.out.println("\n");
                    io.promptEnter();
                    System.out.print("Entrez votre nom : ");
                    String username = io.readString(3);
                    io.clearTerminal();

                    currentPlayer = new Boss(username, 200, 1, new Stats(20, 100, 10));
                    currentPlayer.personnaliser();
                    // System.out.println("[DEBUG] currentPlayer xp: " +
                    // currentPlayer.getExperience());
                    Game.play(currentPlayer);
                    Game.play(currentPlayer);
                    io.clearTerminal();

                    break;
                case 2:
                    System.out.println("Vous avez choisi de charger une partie.");
                    try {
                        // System.out.println("[DEBUG] Chargement des sauvegardes...");
                        try {
                            currentPlayer = Saves.choiceSave();
                            if (currentPlayer != null) {
                                Game.play(currentPlayer);
                            }
                        } catch (NoSaveFoundException e) {
                            System.err.println(e.getMessage());
                        }
                        Thread.sleep(1000);
                        io.promptEnter();
                    } catch (Exception e) {
                        System.err.println(e);
                    }
                    io.clearTerminal();
                    break;
                case 3:
                    System.out.println("Vous avez choisi de quitter.");
                    running = false;
                    io.clearTerminal();
                    break;
                case 5:
                    System.out.println("test sort");

                    // Créons le sort Frostbite
                    Spell frostbite = new Spell(SpellType.FROSTBITE);

                    // Pour simplifier, on met testPerson2 dans une liste d'ennemis
                    java.util.List<Enemy> targets = new java.util.ArrayList<>();
                    // On doit caster Frostbite sur un Enemy, mais testPerson2 est un Person
                    // Pour tester, on peut créer une classe Enemy temporaire ou caster le sort
                    // directement sur HP
                    Enemy enemyTarget = new Knight(200, 20000, new Stats(10, 100, 5));
                    targets.add(enemyTarget);

                    // Lancer le sort
                    // frostbite.cast(testPerson, targets);
                    break;
            }

            // Optional: Uncomment to stop the loop
            // running = false;
        }
    }

    public static void printMenu(String cheminDuFichier) {
        io.clearTerminal();
        io.printCSV(cheminDuFichier);

        io.printLine();
        System.out.println("                      1. Nouvelle Partie");
        System.out.println("                      2. Charger partie");
        System.out.println("                      3. Quitter");
        io.printLine();
    }

    static class IgnoreHandler implements SignalHandler {
        @Override
        public void handle(Signal sig) {
            // Ignote Ctrl+C / Ctrl+Z
        }
    }

}
