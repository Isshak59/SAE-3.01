package main.java.ennemies;

import main.java.person.Enemy;
import main.java.person.Stats;

public class Boot extends Enemy {
    public Boot(int hpmax, int niveau, Stats statistique) {
        super("Boot", hpmax, niveau, statistique);
    }

    

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Nous sommes des bottes pleins de terre !");
    }
}
