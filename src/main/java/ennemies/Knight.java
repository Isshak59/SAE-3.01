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


    public void attack(Person cible) {
        float degat = this.getStatistique().getDamage();
        cible.setHpactuel(cible.getHpactuel()-degat);
        System.out.println("The "+getType()+" attacks and deals "+degat+"damage" );
       
    }


    
}
