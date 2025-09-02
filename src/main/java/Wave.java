package main.java;

import main.java.ennemies.Boot;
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
    private final List<Enemy> ennemisList = new ArrayList<>();
    private List<Enemy> enemies;
    private int indexCourant; // pour suivre quel ennemi vient ensuite
    public static int wave = 0;

    public Wave(int nombreEnnemis) {
        ennemisList.add(new Knight(10, 10, new Stats(10, 50, 5, 0.1, 0.05)));
        ennemisList.add(new Boot(10, 10, new Stats(10, 50, 5, 0.1, 0.05)));
        ennemisList.add(new Magician(10, 10, new Stats(10, 50, 5, 0.1, 0.05)));
        ennemisList.add(new Homer(10, 10, new Stats(10, 50, 5, 0.1, 0.05)));
        indexCourant = nombreEnnemis - 1;
        wave++;
        enemies = new ArrayList<>();
        System.out.println("Initing wave with " + nombreEnnemis + " enemies.");
        for (int i = 0; i < nombreEnnemis; i++) {
            Enemy enemy = ennemisList.get((int) (Math.random() * ennemisList.size()));
            Stats actualStats = enemy.getStatistique();
            switch (enemy.getClass().getName()) {
                case "main.java.ennemies.Knight":
                    // gerer aleatoirement les stats
                    actualStats.setDamage(15);
                    actualStats.setDefense(10);
                    enemies.add(new Knight(50, 1, actualStats));
                    break;
                case "main.java.ennemies.Boot":
                    // gerer aleatoirement les stats plus tard
                    actualStats.setDamage(10);
                    actualStats.setDefense(5);
                    enemies.add(new Boot(50, 1, actualStats));
                    break;
                case "main.java.ennemies.Magician":
                    // gerer aleatoirement les stats plus tard
                    actualStats.setDamage(12);
                    actualStats.setDefense(8);
                    enemies.add(new Magician(50, 1, actualStats));
                    break;
                case "main.java.ennemies.Homer":
                    // gerer aleatoirement les stats plus tard
                    actualStats.setDamage(3);
                    actualStats.setDefense(2);
                    enemies.add(new Homer(50, 1, actualStats));
                    break;
                default:
                    break;
            }
            System.out.println("Adding enemy: " + enemy.getClass().getSimpleName());
            enemies.add(enemy);
        }
    }

    // Retourne le(s) prochain ennemi et avance l’index
    public List<Enemy> prochainEnnemi() {
        List<Enemy> emptyList = new ArrayList<>();

        int random = (int) (Math.random() * 100);
        if (random <= LUCK_GET_MULTI_ENNEMY) {
            int rd = (int) (Math.random() * RANDOM_NUMBER_TO_ADD);
            for (int i = 0; i < rd; i++) {
                emptyList.add(enemies.get(indexCourant));
            }
        }
        Enemy e = enemies.get(indexCourant);
        emptyList.add(e);
        indexCourant--;
        return emptyList;
    }

    // Vérifie si la vague est finie
    public boolean estTerminee() {
        return indexCourant < 0;
    }

    public void afficherEtat() {
        System.out.println("Ennemis restants : " + indexCourant);
    }

    public int getWave() {
        return wave;
    }
}