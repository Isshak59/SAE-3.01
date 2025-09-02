package main.java.ennemies;

import main.java.person.*;

public class Knight extends Enemy {
    public Knight(int hpmax, int niveau, Stats statistique) {
        super("knight", hpmax, niveau, statistique);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Je suis le méchant chevalier !");
    }
}
