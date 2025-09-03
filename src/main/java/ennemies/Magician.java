package main.java.ennemies;

import main.java.person.Enemy;
import main.java.person.Stats;

public class Magician extends Enemy {
    public Magician(int hpmax, int niveau, Stats statistique) {
        super("Magicien", hpmax, niveau, statistique);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Je suis le tout gentil magicien du village !");
        System.out.println("Je suis venu pour te battre et ramener la paix !");
    }
}
