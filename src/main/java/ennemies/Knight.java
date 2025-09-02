package main.java.ennemies;

import main.java.person.*;

public class Knight extends Enemy {
    private int healCooldown;
    private int lastHealWave = 0;

    public Knight(int hpmax, int niveau, Stats statistique, int healCooldown) {
        super("knight", hpmax, niveau, statistique);
        this.healCooldown = healCooldown;
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Je suis un chevalier !");
    }

    public void heal(int currentWave, int healAmount){
        if(currentWave >= lastHealWave + healCooldown) {
            heal(healAmount);
            lastHealWave = currentWave;
            System.out.println("Le chevalier vient de se soigné de " + healAmount + " PV !");
        }
    }

    public void act(int currentWave, Person target) {
        if (getHpactuel() < getHpmax() * 0.4){
            heal(currentWave, 20);
        } else {
            attack(target);
        }
    }


    
}
