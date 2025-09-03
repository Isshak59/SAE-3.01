package main.java.ennemies;

import main.java.person.Enemy;
import main.java.person.Stats;

public class Gerson extends Enemy {
    public Gerson(int hpmax, int niveau, Stats statistique){
        super("Gerson", hpmax, niveau, statistique);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("\"Gyaa Ha Ha!\"\nL'Hammer of Justice s'approche");
    }
}
