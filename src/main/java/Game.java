package main.java;

import java.util.List;
import main.java.ennemies.Boot;
import main.java.ennemies.Homer;
import main.java.ennemies.Knight;
import main.java.ennemies.Magician;
import main.java.person.Boss;
import main.java.person.Enemy;
import main.java.person.Stats;
import main.java.utils.io;

public class Game {
    private static long lastSave = 0;

    public static void play(Boss player) {

        while (player.isAlive()) {
            io.clearTerminal();
            System.out.println("=========== Menu ===========");
            System.out.println(" 1. Bouter un ennemi");
            System.out.println(" 2. Se soigner");
            System.out.println(" 3. Sauvegarder et quitter");
            System.out.println(" 4. <DEMO>. choisir un ennemi");
            System.out.println("============================");

            java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
            possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4));

            int gameChoice = io.readInt(possibilitiesList);
            Wave wave = new Wave((int) (Math.random() * 5));

            switch (gameChoice) {
                case 1:
                    combat(player, wave);
                    break;
                case 2:
                    player.heal(wave.getWave());
                    break;
                case 3:
                    long currentTime = lastSave == 0 ? System.currentTimeMillis() : lastSave;
                    lastSave = currentTime;
                    io.saveGame(currentTime, player);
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

                    java.util.List<Integer> enemyList = new java.util.ArrayList<>();
                    enemyList.addAll(java.util.Arrays.asList(1, 2, 3, 4));
                    int enemyChoice = io.readInt(enemyList);

                    Enemy e;

                    switch (enemyChoice) {
                        case 1:
                            e = new Knight(10, 0, new Stats(0, 10, 0, 0.0, 0.0));
                            break;
                        case 2:
                            e = new Magician(10, 0, new Stats(0, 10, 0, 0.0, 0.0));
                            break;
                        case 3:
                            e = new Boot(10, 0, new Stats(0, 10, 0, 0.0, 0.0));
                            break;
                        case 4:
                            e = new Homer(10, 0, new Stats(0, 10, 0, 0.0, 0.0));
                            break;
                        default:
                            e = new Knight(10, 0, new Stats(0, 10, 0, 0.0, 0.0));
                            break;
                    }

                    menuInCombat(player, List.of(e));

                    break;

            }
        }
    }

    static void inGameMenu(Boss player) {
        io.clearTerminal();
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

    static void combat(Boss player, Wave wave) {
        io.clearTerminal();
        while (!wave.estTerminee() && player.isAlive()) {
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

            if (!player.isAlive()) {
                io.clearTerminal();
                System.out.println("Vous êtes mort !");
                io.promptEnter();
            } else {
                System.out.println("Vous avez vaincu l'ennemi !");
                // Join le vec pour avoir les name sur une ligne join par virgule
                String enemyNames = enemies.size() > 1
                        ? String.join(", ", enemies.stream().map(Enemy::getType).toList())
                        : enemies.get(0).getType();
                System.out.println("Ennemis vaincus : " + enemyNames);
                // fais le total des xp des enemies via map
                System.out.println("Vous gagnez " + enemies.stream().mapToDouble(Enemy::getExperience).sum() +
                        " points d'expérience.");
                // fais le total des xp des enemies via map et ajoute au joueur actuel
                player.setExperience(enemies.stream().mapToDouble(Enemy::getExperience).sum() + player.getExperience());
                System.out.println();
                io.promptEnter();
                io.clearTerminal();
            }

        }
    }

    static void menuInCombat(Boss player, List<Enemy> enemy) {
        io.printLine();
        System.out.println("=== Menu de Combat ===");
        System.out.println(" 1. Attaquer");
        System.out.println(" 2. Utiliser de la magie");
        System.out.println(" 3. Voir mes statistiques");
        System.out.println(" 4. Voir les statistiques de l'ennemi");
        System.out.println(" 5. <DEMO> Tuer l'ennemi");
        System.out.println(" 6. <DEMO> Se tuer");
        System.out.println("=======================");

        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4, 5, 6));

        int combatChoice = io.readInt(possibilitiesList);
        io.clearTerminal();

        switch (combatChoice) {
            case 1:
                if (enemy.size() > 1) {
                    // get all enemies and half attack both
                    // pour l'instant faire comme ca prc la flemme t'as vu
                    for (Enemy e : enemy) {
                        player.attack(e, player.getStatistique().getDamage() / enemy.size());
                    }
                    return;
                }
                Enemy enemyTarget = enemy.get(0);
                player.attack(enemyTarget);
                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                    System.err.println(e);
                }
                io.clearTerminal();
                break;
            case 2:
                player.useSpell(enemy);
                io.promptEnter();
                break;
            case 3:
                io.clearTerminal();
                System.out.println(player.getStatistique());
                io.promptEnter();
                io.clearTerminal();
                break;
            case 4:
                io.clearTerminal();
                System.out.println(enemy);
                io.promptEnter();
                io.clearTerminal();
                break;
            case 5:
                // appel au kill sur chaque ennemi prc vasy si on cheat pas c'est pas drole
                // ahaha xd mdrr lol drole
                enemy.forEach(Enemy::kill);
                break;
            case 6:
                player.kill();
                break;
        }
    }
}
