package main.java.ennemies;

import main.java.person.Enemy;
import main.java.person.Stats;
import main.java.utils.Couleur;
import main.java.utils.io;

public class Boot extends Enemy {
    public Boot(int hpmax, int niveau, Stats statistique) {
        super("Boot", hpmax, niveau, statistique);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println(Couleur.BLEU);
        io.lineDelayedPrint(io.bubbleString("Nous sommes des bottes pleines de terre !"), 10);
        System.out.println(Couleur.RESET);
    }
}
