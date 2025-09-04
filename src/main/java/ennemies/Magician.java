package main.java.ennemies;

import main.java.person.Enemy;
import main.java.person.Stats;
import main.java.utils.Couleur;
import main.java.utils.io;

public class Magician extends Enemy {
    public Magician(int hpmax, int niveau, Stats statistique) {
        super("Magicien", hpmax, niveau, statistique);
    }

    @Override
    public void afficher() {
        super.afficher();
        io.wait(500);
        System.out.println(Couleur.BLEU);
        io.lineDelayedPrint(io.bubbleString("Je suis le tout gentil magicien du village !"), 10);
        io.lineDelayedPrint(io.bubbleString("Je suis venu pour te battre et ramener la paix !"), 10);
        System.out.println(Couleur.RESET);
    }
}
