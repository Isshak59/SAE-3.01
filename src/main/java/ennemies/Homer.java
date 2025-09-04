package main.java.ennemies;

import main.java.person.Enemy;
import main.java.utils.Couleur;
import main.java.utils.io;

public class Homer extends Enemy {
    public Homer(int hpmax, int niveau, main.java.person.Stats statistique) {
        super("Homer", hpmax, niveau, statistique, "ressources/enemies/homer.txt");
    }

    @Override
    public void afficher() {
        System.out.println(Couleur.JAUNE);
        super.afficher();
        io.lineDelayedPrint(io.bubbleString("Rends moi mon donut sucré au sucre !"), 10);
        System.out.println(Couleur.RESET);
    }
}
