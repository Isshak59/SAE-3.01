package main.java;

import java.util.List;

import main.java.ennemies.Knight;
import main.java.person.Enemy;
import main.java.person.Person;
import main.java.person.Stats;
import main.java.utils.io;

public class Game {
    public static void play(Person player) {
        boolean dead = false;

        while (!dead) {
            inGameMenu(player);
        }
    }

    static void inGameMenu(Person player) {
        // io.clearTerminal();
        System.out.println("=========== Menu ===========");
        System.out.println(" 1. Chercher un ennemi");
        System.out.println(" 2. Se soigner");
        System.out.println(" 3. Sauvegarder et quitter");
        System.out.println("============================");

        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3));

        int gameChoice = io.readInt(possibilitiesList);

        Wave wave = new Wave((int) (Math.random() * 5) + 1);

        switch (gameChoice) {
            case 1:
                combat(player, wave);
                break;
            case 2:
                player.heal(wave.getWave());
                break;
            case 3:
                System.exit(0);
                break;
        }

    }

    static void combat(Person player, Wave wave) {
        // io.clearTerminal();
        while (!wave.estTerminee()) {
            List<Enemy> enemies = wave.prochainEnnemi();
            if (enemies.size() > 1) {
                System.out.println("Plusieurs ennemis arrivent !");
                // for (Enemy enemy : enemies) {

                // while (enemy.isAlive()) {
                // System.out.println(" === Combat ===");
                // enemy.afficher();
                // menuInCombat(player, enemy);
                // }
                // }
                io.printMultiEnemies(enemies);
                menuInCombat(player, enemies);
            } else {

                Enemy enemy = enemies.get(0);
                while (enemy.isAlive()) {
                    System.out.println("        === Combat ===");
                    enemy.afficher();
                    menuInCombat(player, enemies);
                }
            }
        }
    }

    static void menuInCombat(Person player, List<Enemy> enemy) {
        io.printLine();
        System.out.println("=== Menu de Combat ===");
        System.out.println(" 1. Attaquer");
        System.out.println(" 2. Utiliser de la magie");
        System.out.println(" 3. Voir mes statistiques");
        System.out.println(" 4. Voir les statistiques de l'ennemi");
        System.out.println("=======================");

        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4));

        int combatChoice = io.readInt(possibilitiesList);

        switch (combatChoice) {
            case 1:
                if (enemy.size() > 1) {
                    System.out.println("Plusieurs ennemis détectés ! mais vsy on les attaques pas j'ai la flemme");
                    return;
                }
                Enemy enemyTarget = enemy.get(0);
                player.attack(enemyTarget);
                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                    System.err.println(e);
                }
                // io.clearTerminal();
                break;
            case 2:
                System.out.println("La magie n'est pas encore complètement implémentée");
                System.out.println("Appuyez sur entrée pour continuer...");
                // io.readString();
                break;
            case 3:
                // io.clearTerminal();
                System.out.println(player.getStatistique());
                System.out.println("Appuyez sur entrée pour continuer...");
                io.readString();
                // io.clearTerminal();
                break;
            case 4:
                // io.clearTerminal();
                System.out.println(enemy);
                System.out.println("Appuyez sur entrée pour continuer...");
                io.readString();
                // io.clearTerminal();
                break;
        }
    }
}
