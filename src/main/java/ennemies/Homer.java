package main.java.ennemies;

import main.java.person.Enemy;

public class Homer extends Enemy {
    public Homer(int hpmax, int niveau, main.java.person.Stats statistique) {
        super("Homer", hpmax, niveau, statistique, "ressources/ennemies/homer.txt");
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Rends moi mon donut sucré au sucre !");
    }
}
