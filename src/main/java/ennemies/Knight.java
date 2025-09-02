package main.java.ennemies;

import main.java.person.*;

public class Knight extends Enemy {

    public Knight(int hpmax, int niveau, Stats statistique, int healCooldown) {
        super("knight", hpmax, niveau, statistique);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Je suis un chevalier !");
    }

    public void act(int currentWave, Person target) {
        if (getHpactuel() < getHpmax() * 0.4){
            heal(currentWave, 20);
        } else {
            attack(target);
        }
    }
}
