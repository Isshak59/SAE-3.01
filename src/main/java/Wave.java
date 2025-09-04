package main.java;

import main.java.ennemies.Boot;
import main.java.ennemies.Gerson;
import main.java.ennemies.Homer;
import main.java.ennemies.Knight;
import main.java.ennemies.Magician;
import main.java.person.Enemy;
import main.java.person.Stats;

import java.util.ArrayList;
import java.util.List;

public class Wave {
    private final int LUCK_GET_MULTI_ENNEMY = 50;
    private final int RANDOM_NUMBER_TO_ADD = 3;
    private final List<Enemy> enemies;
    private int indexCourant;
    public static int wave = 0;

    private static int knightHp = 60;
    private static int knightDmg = 12;
    private static int knightDef = 8;

    private static int bootHp = 40;
    private static int bootDmg = 8;
    private static int bootDef = 12;

    private static int magicianHp = 45;
    private static int magicianDmg = 15;
    private static int magicianDef = 5;

    private static int homerHp = 55;
    private static int homerDmg = 10;
    private static int homerDef = 7;

    private static int gersonHp = 50;
    private static int gersonDmg = 15;
    private static int gersonDef = 10;

    public Wave(int nombreEnnemis) {
        wave++;

        if (wave % 2 == 0) {
            evolveAllStats();
        }

        indexCourant = nombreEnnemis - 1;
        enemies = new ArrayList<>();

        System.out.println("Debut de la vague " + wave + " avec " + nombreEnnemis + " ennemies.");

        for (int i = 0; i < nombreEnnemis; i++) {
            Enemy enemy;
            int choice = (int) (Math.random() * 5);

            switch (choice) {
                case 0:
                    Stats s = new Stats(knightDmg, knightHp, knightDef, 0.1, 0.05);
                    enemy = new Knight(knightHp, 1, s);
                    break;
                case 1:
                    Stats s1 = new Stats(bootDmg, bootHp, bootDef, 0.1, 0.05);
                    enemy = new Boot(bootHp, 1, s1);
                    break;
                case 2:
                    Stats s2 = new Stats(magicianDmg, magicianHp, magicianDef, 0.1, 0.05);
                    enemy = new Magician(magicianHp, 1, s2);
                    break;
                case 3:
                    Stats s3 = new Stats(homerDmg, homerHp, homerDef, 0.1, 0.05);
                    enemy = new Homer(homerHp, 1, s3);
                    break;
                default:
                    Stats s4 = new Stats(gersonDmg, gersonHp, gersonDef, 0.1, 0.05);
                    enemy = new Gerson(gersonHp, 1, s4);
                    break;
            }

            enemies.add(enemy);
        }
    }

    private void evolveAllStats() {
        knightHp += (int) (knightHp * 1.2);
        knightDmg += (int) (knightDmg * 1.2);
        knightDef += (int) (knightDef * 1.2);

        bootHp += (int) (bootHp * 1.2);
        bootDmg += (int) (bootDmg * 1.2);
        bootDef += (int) (bootDef * 1.2);

        magicianHp += (int) (magicianHp * 1.2);
        magicianDmg += (int) (magicianDmg * 1.2);
        magicianDef += (int) (magicianDef * 1.2);

        homerHp += (int) (homerHp * 1.2);
        homerDmg += (int) (homerDmg * 1.2);
        homerDef += (int) (homerDef * 1.2);

    }

    public List<Enemy> prochainEnnemi() {
        List<Enemy> result = new ArrayList<>();

        int random = (int) (Math.random() * 100);
        int numEnemies = 1;
        if (random <= LUCK_GET_MULTI_ENNEMY) {
            numEnemies += (int) (Math.random() * RANDOM_NUMBER_TO_ADD); // 1 to RANDOM_NUMBER_TO_ADD more
        }

        // Ensure we don't go below 0
        int startIdx = Math.max(0, indexCourant - numEnemies + 1);
        for (int i = indexCourant; i >= startIdx; i--) {
            result.add(enemies.get(i));
        }
        indexCourant = startIdx - 1;
        return result;
    }

    public boolean estTerminee() {
        return indexCourant < 0;
    }

    public int getWave() {
        return wave;
    }
}