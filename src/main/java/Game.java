package main.java;

import java.util.List;
import main.java.ennemies.*;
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
        System.out.println(" 2. Se soigner");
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
                player.heal(wave.getWave());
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
                    case 5:
                        e = new Gerson(10, 0, new Stats(0, 10, 0, 0.0, 0.0));
                        break;
                    default:
                        e = new Knight(10, 0, new Stats(0, 10, 0, 0.0, 0.0));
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
        while (!wave.estTerminee() && player.isAlive()) {
            List<Enemy> enemies = wave.prochainEnnemi();
            if (enemies.size() > 1) {
                System.out.println("⚠️ Plusieurs ennemis arrivent !");
                //io.printMultiEnemies(enemies);
                enemies.get(0).afficher(); // est-ce qu'on a vraiment besoin de montrer *tout* les enemies alors que c'est tous le même type ?
                System.out.println("\n⚠️ Il y a " + enemies.size() + " " + enemies.get(0).getType() + "s au total.");
                io.promptEnter("\nContinuer...");
                menuInCombat(player, enemies, wave);
            } else {
                Enemy enemy = enemies.get(0);
                while (enemy.isAlive()) {
                    System.out.println("        === Combat ===");
                    enemy.afficher();
                    io.promptEnter("\nContinuer...");
                    menuInCombat(player, enemies, wave);
                }
            }

            if (!player.isAlive()) {
                io.clearTerminal();
                System.out.println("Vous êtes mort !");
                io.promptEnter();
            } else {
                // Join le vec pour avoir les name sur une ligne join par virgule
                String enemyNames = enemies.size() > 1
                        ? String.join(", ", enemies.stream().map(Enemy::getType).toList())
                        : enemies.get(0).getType();
                if (enemies.size() > 1) {
                    System.out.println("Ennemis vaincus : " + enemyNames);
                }
                // fais le total des xp des enemies via map
                System.out.println("Vous gagnez " + enemies.stream().mapToDouble(Enemy::getExperience).sum() +
                        " points d'expérience.");
                // fais le total des xp des enemies via map et ajoute au joueur actuel
                // System.out.println(
                        // "[DEBUG] current new xp player:" + (enemies.stream().mapToDouble(Enemy::getExperience).sum()
                                // + player.getExperience()));
                player.setExperience(enemies.stream().mapToDouble(Enemy::getExperience).sum() + player.getExperience());
                System.out.println();
                io.promptEnter();
                io.clearTerminal();
            }

        }
    }

    static void menuInCombat(Boss player, List<Enemy> enemies, Wave wave) {

        io.clearTerminal();

        System.out.println(player.getName() + " lv " + player.getNiveau() + ": " + player.getHp() + "/"
                + player.getHpmax()
                + "PV\n=== Menu de Combat ===\n 1. Attaquer\n 2. Utiliser de la magie\n 3. Voir mes statistiques\n 4. Voir les statistiques de l'ennemi\n 5. <DEMO> Tuer l'ennemi\n 6. <DEMO> Se tuer\n======================");

        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2, 3, 4, 5, 6));

        int combatChoice = io.readInt(possibilitiesList);
        io.clearTerminal();

        switch (combatChoice) {
            case 1:
                // if (enemies.size()>1) {
                // //...
                // }
                // else{
                // player.attack(enemies.get(0));
                // }

                if (enemies.size() > 1) {

                    for (Enemy e : enemies) {
                        player.attack(e, player.getStatistique().getDamage() / enemies.size());
                        e.act(wave.getWave(), player);
                    }
                    return;
                }
                Enemy enemyTarget = enemies.get(0);
                player.attack(enemyTarget);
                enemyTarget.act(wave.getWave(), player);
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
}
