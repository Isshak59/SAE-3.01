package main.java;

import main.java.ennemies.*;
import main.java.person.Enemy;
import main.java.person.Person;
import main.java.person.Stats;
import main.java.utils.io;
import main.java.person.Spell;
import main.java.person.SpellType;

public class Game {

    public static void main(String[] args) {
        boolean running = true;
        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
        // testPerson is like a player and testPerson2 can be interpret as a
        // enemy
        Person testPerson = new Person(100, 1, new Stats(10, 100, 5, 0.1, 0.5));
        Person testPerson2 = new Person(80, 1, new Stats(8, 80, 3, 0.2, 0.3));

        while (running) {
            printMenu("ressources/image.csv");

            int choice = io.readInt(possibilitiesList);

            switch (choice) {
                case 1:
                    io.clearTerminal();
                    System.out.println("Vous avez choisi de commencer une nouvelle partie.");
                    try {
                        Thread.sleep(1000);
                    } catch (Exception e) {
                        System.err.println(e);
                    }
                    io.clearTerminal();

                    Story.afficheStory();
                    try {
                        Thread.sleep(5000);
                    } catch (Exception e) {
                        System.err.println(e);
                    }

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
                    System.out.println("Vous avez choisi d'attaquer le personnage 2.");
                    testPerson.attack(testPerson2);
                    System.out.println("Person2 current health: " + testPerson2.getHpactuel());
                    if (!testPerson2.isAlive()) {
                        System.out.println("Person2 is dead.");
                    }
                    break;
                case 6:
                    System.out.println("Vous avez choisi de soigner le personnage 2.");
                    testPerson2.heal(20);
                    System.out.println("Person2 current health: " + testPerson2.getHpactuel());
                    break;
                case 7:
                    System.out.println("Vous avez choisi de passer à la vague d'ennemis.");
                    Wave wave = new Wave(5);
                    while (!wave.estTerminee()) {
                        wave.afficherEtat();
                        Enemy e = wave.prochainEnnemi();
                        e.afficher();
                        System.out.println(e);
                    }
                    break;
                case 8:
                    System.out.println("Vous allez faire un choix:");
                    try {
                        Thread.sleep(1000);
                    } catch (Exception e) {
                        System.err.println(e);
                    }
                    io.clearTerminal();
                    // testPerson.doSomething(testPerson2);
                    /*
                     * default:
                     * System.out.println("Choix invalide. Veuillez réessayer.");
                     * break;
                     */

                case 9:
                    System.out.println("test sort");
                    
                    // Créons le sort Frostbite
                    Spell frostbite = new Spell(SpellType.FROSTBITE);

                    // Pour simplifier, on met testPerson2 dans une liste d'ennemis
                    java.util.List<Enemy> targets = new java.util.ArrayList<>();
                    // On doit caster Frostbite sur un Enemy, mais testPerson2 est un Person
                    // Pour tester, on peut créer une classe Enemy temporaire ou caster le sort directement sur HP
                    Enemy enemyTarget = new Knight(200, 20000, new Stats(10, 100, 5, 0.1, 0.5), 3);
                    targets.add(enemyTarget);

                    // Lancer le sort
                    frostbite.cast(testPerson, targets);
                    break;
            }

            // Optional: Uncomment to stop the loop8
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
