package main.java.ennemies;

import main.java.person.*;
import main.java.utils.Couleur;
import main.java.utils.io;

public class Knight extends Enemy {

    public Knight(int hpmax, int niveau, Stats statistique) {
        super("knight", hpmax, niveau, statistique);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println(Couleur.CYAN);
        io.lineDelayedPrint(io.bubbleString("Je suis un chevalier !"), 10);
        System.out.println(Couleur.RESET);
    }
}
