package main.java.ennemies;

import main.java.person.Enemy;
import main.java.person.Stats;
import main.java.utils.Couleur;
import main.java.utils.io;

public class Gerson extends Enemy {
    public Gerson(int hpmax, int niveau, Stats statistique){
        super("Gerson", hpmax, niveau, statistique);
    }

    @Override
    public void afficher() {
        super.afficher();
        io.wait(500);
        System.out.println(Couleur.BLEU);
        io.lineDelayedPrint(io.bubbleString("Gyaa Ha Ha!"), 10);
        io.lineDelayedPrint(io.bubbleString("L'Hammer of Justice s'approche"), 10);
        System.out.println(Couleur.RESET);
    }
}
