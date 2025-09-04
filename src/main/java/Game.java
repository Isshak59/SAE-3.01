package main.java;

import java.util.List;
import main.java.ennemies.*;
import main.java.utils.Couleur;
import main.java.utils.Saves;
import main.java.utils.io;
import main.java.person.*;;

public class Game {
    private static long lastSave = 0;

    public static void play(Boss player) {
        while (player.isAlive()) {
            io.clearTerminal();
            gameMenu(player);
        }
    }

    static void gameMenu(Boss player) {
        io.clearTerminal();
        System.out.println("=========== Menu ===========");
        System.out.println(" 1. Se battre");
        System.out.println(" 2. Dépenser des points de compétence");
        System.out.println(" 3. Sauvegarder et quitter");
        System.out.println(" 4. <DEMO>. choisir un ennemi");
        System.out.println("============================");

        final java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4));

        final int gameChoice = io.readInt(possibilitiesList);

        Wave wave = new Wave((int) (Math.random() * 5) + 1);

        switch (gameChoice) {
            case 1:
                combat(player, wave);
                break;
            case 2:
                player.personnaliser();
                io.clearTerminal();
                break;
            case 3:
                final long currentTime = lastSave == 0 ? System.currentTimeMillis() : lastSave;
                lastSave = currentTime;
                Saves.saveGame(currentTime, player);
                System.out.println("Partie sauvegardée !");
                io.promptEnter();
                System.exit(0);
                break;
            case 4:
                io.clearTerminal();
                System.out.println(" 1. Chevalier");
                System.out.println(" 2. Mage");
                System.out.println(" 3. Bottes");
                System.out.println(" 4. Homer");
                System.out.println(" 5. Gerson");

                final java.util.List<Integer> enemyList = new java.util.ArrayList<>();
                enemyList.addAll(java.util.Arrays.asList(1, 2, 3, 4, 5));
                final int enemyChoice = io.readInt(enemyList);

                Enemy e;

                switch (enemyChoice) {
                    case 1:
                        e = new Knight(10, 0, new Stats(0, 10, 0));
                        break;
                    case 2:
                        e = new Magician(10, 0, new Stats(0, 10, 0));
                        break;
                    case 3:
                        e = new Boot(10, 0, new Stats(0, 10, 0));
                        break;
                    case 4:
                        e = new Homer(10, 0, new Stats(0, 10, 0));
                        break;
                    case 5:
                        e = new Gerson(10, 0, new Stats(0, 10, 0));
                        break;
                    default:
                        e = new Knight(10, 0, new Stats(0, 10, 0));
                        break;
                }

                io.clearTerminal();
                e.afficher();
                menuInCombat(player, List.of(e), wave);

                break;

        }
    }

    static void combat(Boss player, Wave wave) {
        io.clearTerminal();
        // Loop principale du combat: ça continue tant que la vague n'est pas terminée
        // et que le joueur est en vie
        while (!wave.estTerminee() && player.isAlive()) {
            List<Enemy> enemies = wave.prochainEnnemi();
            if (enemies.isEmpty()) {
                break;
            }

            if (enemies.size() > 1) {
                System.out.println("⚠️ Plusieurs ennemis arrivent !");
                io.wait(500);
                enemies.get(0).afficher();
                Couleur.printJaune("\n⚠️ Il y a " + enemies.size() + " " + enemies.get(0).getType() + "s au total.");
                io.promptEnter("\nContinuer...");

                while (player.isAlive() && enemies.stream().anyMatch(Enemy::isAlive)) {
                    menuInCombatMultipleEnemies(player, enemies, wave);
                }
            } else {
                Enemy enemy = enemies.get(0);

                while (player.isAlive() && enemy.isAlive()) {
                    System.out.println("        === Combat ===");
                    enemy.afficher();
                    io.promptEnter("\nContinuer...");
                    menuInCombat(player, List.of(enemy), wave);
                }
            }

            // Après le combat, on check l'état du joueur
            if (!player.isAlive()) {
                io.clearTerminal();
                Couleur.printRouge("💀 Vous êtes mort !");
                io.promptEnter();
                break;
            }

            // Après le combat, on check l'état des ennemis
            boolean allEnemiesDead = enemies.stream().noneMatch(Enemy::isAlive);
            if (allEnemiesDead) {
                String enemyNames = enemies.size() > 1
                        ? String.join(", ", enemies.stream().map(Enemy::getType).toList())
                        : enemies.get(0).getType();
                Couleur.printVert("\n🏆 Vous avez vaincu " + enemyNames + "\n");
                double totalXP = enemies.stream().mapToDouble(Enemy::getExperience).sum();
                System.out.println("Vous gagnez " + totalXP + " points d'expérience.");
                player.setExperience(player.getExperience() + totalXP);
                System.out.println();
                io.promptEnter();
                io.clearTerminal();
            }
        }
    }

    static void menuInCombatMultipleEnemies(Boss player, List<Enemy> enemies, Wave wave) {
        io.clearTerminal();

        System.out.println(player.getName() + " lv " + player.getNiveau() + ": " + player.getHp() + "/"
                + player.getHpmax() + " PV");
        System.out.println("=== Menu de Combat ===");
        System.out.println(" 1. Attaquer");
        System.out.println(" 2. Utiliser de la magie");
        System.out.println(" 3. Voir mes statistiques");
        System.out.println(" 4. Voir les statistiques de l'ennemi");
        System.out.println(" 5. <DEMO> Tuer l'ennemi");
        System.out.println(" 6. <DEMO> Se tuer");
        System.out.println("======================");

        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4, 5, 6));

        int combatChoice = io.readInt(possibilitiesList);
        io.clearTerminal();

        switch (combatChoice) {
            case 1:
                Enemy e = pickEnemy(enemies);
                player.attack(e);
                // for (Enemy enemy : enemies) {
                // System.out.println("[DEBUG]");
                // System.out.println(enemy);
                // }
                enemies.stream().filter(Enemy::isAlive).forEach(enemy -> enemy.act(wave.getWave(), player));
                io.promptEnter();
                io.clearTerminal();
                break;
            case 2:
                player.useSpell(enemies);
                io.promptEnter();
                io.clearTerminal();
                break;
            case 3:
                io.clearTerminal();
                System.out.println(player.getStatistique());
                io.promptEnter();
                io.clearTerminal();
                break;
            case 4:
                io.clearTerminal();
                System.out.println(enemies);
                io.promptEnter();
                io.clearTerminal();
                break;
            case 5:
                // appel au kill sur chaque ennemi prc vasy si on cheat pas c'est pas drole
                enemies.forEach(Enemy::kill);
                break;
            case 6:
                player.kill();
                break;
        }
    }

    private static Enemy pickEnemy(List<Enemy> enemies) {
        // Montrer la liste des ennemis et laisser l'utilisateur choisir
        System.out.println("Choisissez un ennemi:");
        // sort enemies and remove dead ones
        enemies = enemies.stream().filter(Enemy::isAlive).toList();
        if (enemies.isEmpty()) {
            System.out.println("Il n'y a plus d'ennemis vivants.");
            return null;
        }
        for (int i = 0; i < enemies.size(); i++) {
            System.out.println(" " + (i + 1) + ". " + enemies.get(i).smallToString());
        }
        System.out.print("\n> ");
        int choice = io.readInt(java.util.stream.IntStream.rangeClosed(1, enemies.size()).boxed().toList());
        return enemies.get(choice - 1);
    }

    private static void menuInCombat(Boss player, List<Enemy> enemies, Wave wave) {
        io.clearTerminal();

        Enemy enemy = enemies.get(0);
        System.out.println(player.getName() + " lv " + player.getNiveau() + ": " + player.getHp() + "/"
                + player.getHpmax() + " PV");
        System.out.println("=== Menu de Combat ===");
        System.out.println(" 1. Attaquer");
        System.out.println(" 2. Utiliser de la magie");
        System.out.println(" 3. Voir mes statistiques");
        System.out.println(" 4. Voir les statistiques de l'ennemi");
        System.out.println(" 5. <DEMO> Tuer l'ennemi");
        System.out.println(" 6. <DEMO> Se tuer");
        System.out.println("======================");

        List<Integer> choices = java.util.Arrays.asList(1, 2, 3, 4, 5, 6);
        int choice = io.readInt(choices);
        io.clearTerminal();

        switch (choice) {
            case 1: // Attaquer
                player.attack(enemy);
                enemy.act(wave.getWave(), player);
                io.promptEnter();
                io.clearTerminal();
                break;
            case 2: // Utiliser de la magie
                player.useSpell(List.of(enemy));
                io.promptEnter();
                io.clearTerminal();
                break;
            case 3: // Voir mes statistiques
                System.out.println(player.getStatistique());
                io.promptEnter();
                io.clearTerminal();
                break;
            case 4: // Voir les statistiques de l'ennemi
                System.out.println(enemy);
                io.promptEnter();
                io.clearTerminal();
                break;
            case 5: // <DEMO> Tuer l'ennemi
                enemy.kill();
                io.promptEnter("Ennemi tué (cheat mode). Continuer...");
                io.clearTerminal();
                break;
            case 6: // <DEMO> Se tuer
                player.kill();
                io.promptEnter("Vous vous êtes tué (cheat mode). Continuer...");
                io.clearTerminal();
                break;
        }
    }
}
