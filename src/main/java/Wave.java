package main.java;
import main.java.ennemies.Knight;
import main.java.person.Enemy;
import main.java.person.Stats;
import java.util.ArrayList;
import java.util.List;

public class Wave {
    private List<Enemy> enemies;
    private int indexCourant; // pour suivre quel ennemi vient ensuite
    public static int numeroVague = 0;

    public Wave(int nombreEnnemis) {
        enemies = new ArrayList<>();
        indexCourant = 0;
        numeroVague++;

        for (int i = 0; i < nombreEnnemis; i++) {
            Stats stats = new Stats(10, 50, 5, 0.1, 0.05);
            Enemy enemy = new Knight(50, 1, stats);
            enemies.add(enemy);
        }
    }

    // Retourne le prochain ennemi et avance l’index
    public Enemy prochainEnnemi() {
        
        Enemy e = enemies.get(indexCourant);
        indexCourant++;
        return e;
        
    }

        // Vérifie si la vague est finie
    public boolean estTerminee() {
        return indexCourant >= enemies.size();
    }

    public void afficherEtat() {
        System.out.println("Ennemis restants : " + (enemies.size() - indexCourant));
    }
}