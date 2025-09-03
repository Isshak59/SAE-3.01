package main.java;

import java.util.ArrayList;
import java.util.List;

import main.java.ennemies.*;
import main.java.person.Boss;
import main.java.person.Enemy;
import main.java.person.Stats;
import main.java.utils.io;
import main.java.person.Spell;
import main.java.person.SpellType;
import main.java.person.Boss;


public class Main {

    public static void main(String[] args) {
        boolean running = true;
        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4, 5));

<<<<<<< HEAD
        Person testPerson = new Person("TestPerson", 100, 1, new Stats(4, 100, 5, 0.1, 0.5));
        Person testPerson2 = new Person("TestPerson2", 80, 1, new Stats(8, 80, 3, 0.2, 0.3));
        
=======
        Boss testPerson = new Boss("TestBoss", 100, 1, new Stats(4, 100, 5, 0.1, 0.5));
>>>>>>> 9181de53e6dc1674d49256a49527f9d867cf6a52

        while (running) {
            printMenu("ressources/image.csv");

            int choice = io.readInt(possibilitiesList);

            switch (choice) {
                case 1:
                    io.clearTerminal();
                    System.out.println("\nVous avez choisi de commencer une nouvelle partie.");
                    try {
                        Thread.sleep(1000);
                    } catch (Exception e) {
                        System.err.println(e);
                    }
                    io.clearTerminal();

                    Story.afficheStory();
                    System.out.println("\n");
                    io.promptEnter();

<<<<<<< HEAD
                    System.out.println("\nAppuyez sur entrée pour continuer...");
                    io.readString();
                    Stats StatBoss = new Stats(1, 1, 1, 1, 1);
                    Boss boss = new Boss(100,20,StatBoss);
                    boss.personnaliser();
                    Game.play(boss);
=======
                    System.out.println("Entrez votre nom :");
                    String username = io.readString();

                    Boss userBoss = new Boss(username, 100, 1, new Stats(4, 100, 5, 0.1, 0.5));

                    Game.play(userBoss);
>>>>>>> 9181de53e6dc1674d49256a49527f9d867cf6a52

                    io.clearTerminal();

                    break;
                case 2:
                    System.out.println("Vous avez choisi de charger une partie.");
                    try {
                        Thread.sleep(1000);
                    } catch (Exception e) {
                        System.err.println(e);
                    }
                    io.clearTerminal();
                    break;
                case 3:
                    System.out.println("Vous avez choisi de sauvegarder une partie.");
                    try {
                        Thread.sleep(1000);
                    } catch (Exception e) {
                        System.err.println(e);
                    }
                    io.clearTerminal();
                    break;
                case 4:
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
                    Enemy enemyTarget = new Knight(200, 20000, new Stats(10, 100, 5, 0.1, 0.5));
                    targets.add(enemyTarget);

                    // Lancer le sort
                    frostbite.cast(testPerson, targets);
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
        System.out.println("                      3. Sauvegarder partie");
        System.out.println("                      4. Quitter");
        io.printLine();
    }
}
