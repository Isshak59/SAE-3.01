package main.java.person;

import java.lang.Math;

import main.java.utils.io;

public class Person {
    private final double LEVELUP_DAMAGE = 5.0;
    private final double LEVELUP_HEALTH = 10.0;
    private final double LEVELUP_DEFENSE = 3.0;
    private final double LEVELUP_DODGE_CHANCE = 1.0;
    private final double LEVELUP_DROP_LUCK = 0.5;
    
    private Stats statistique; // à changé en fonction de la classe (je sais pas que ce que t'as fais)
    private float hpmax;
    private float hpactuel;
    private int niveau;
    private float experience;
    private boolean alive = true;
    private int healCooldown;
    private int lastHealWave = 0;

    public Person(int hpmax, int niveau, Stats statistique) {
        this.hpmax = hpmax;
        this.hpactuel = hpmax;
        this.niveau = niveau;
        this.experience = 0;
        this.statistique = statistique;
    }

    public boolean isAlive() {
        return alive;
    }

    public Stats getStatistique() {
        return statistique;
    }

    public void setStatistique(Stats statistique) {
        this.statistique = statistique;
    }

    public float getHpmax() {
        return hpmax;
    }

    public void setHpmax(float hpmax) {
        this.hpmax = hpmax;
    }

    public float getHpactuel() {
        return hpactuel;
    }

    public void setHpactuel(float hpactuel) {
        this.hpactuel = hpactuel;
    }

    public int getNiveau() {
        return niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    public float getExperience() {
        return experience;
    }

    /**
     * Sets the experience points for the character and checks for level up.
     * 
     * @param experience The amount of experience to set.
     */
    public void setExperience(float experience) {
        this.experience = experience;
        if (this.experience >= this.niveau) {
            this.levelUp(LEVELUP_DAMAGE * this.niveau, LEVELUP_HEALTH * this.niveau, LEVELUP_DEFENSE * this.niveau,
                    LEVELUP_DODGE_CHANCE * this.niveau, LEVELUP_DROP_LUCK * this.niveau);
        }
    }

    /**
     * Levels up the character by increasing their stats.
     * 
     * @param damage       The amount of damage to add.
     * 
     * @param health       The amount of health to add.
     * 
     * @param defense      The amount of defense to add.
     * 
     * @param dodge_chance The amount of dodge chance to add.
     * 
     * @param drop_luck    The amount of drop luck to add.
     */
    private void levelUp(double damage, double health, double defense, double dodge_chance, double drop_luck) {
        this.statistique.levelUp(damage, health, defense, dodge_chance, drop_luck);
    }

    /**
     * Attacks the specified target.
     * 
     * @param target The target to attack.
     */
    public void attack(Person target) {
        double damage = this.statistique.getDamage();
        System.out.println("A pris " + damage + " de dégâts");
        target.takeDamage(damage);
    }

    /**
     * Takes damage from an attack.
     * 
     * @param damage The amount of damage to take.
     */
    public void takeDamage(double damage) {
        this.hpactuel -= Math.max(0, damage - this.statistique.getDefense());
        if (this.hpactuel <= 0) {
            this.alive = false;
        }
    }

    /**
     * NE PAS UTILISER CE HEAL
     * Ce heal ne prends pas en compte le cooldown
     * @param amount
     */
    public void heal(int amount) {
        System.out.println("soin");
        this.hpactuel += amount;
        if (hpactuel > hpmax) {
            hpactuel = hpmax;
        }
    }

    /**
     * UTILISE CE HEAL ET PAS L'AUTRE
     * Ce heal prends en compte le cooldown
     * @param currentWave
     * @param healAmount
     */
    public void heal(int currentWave, int healAmount){
        if(currentWave >= lastHealWave + healCooldown) {
            heal(healAmount);
            lastHealWave = currentWave;
            System.out.println("Soig de " + healAmount + " PV !");
        }
    }

    public void doSomething(Person other){
        
        io.printLine();
        System.out.println(" 1. Attaquer");
        System.out.println(" 2. Se soigner");
        io.printLine();

        java.util.List<Integer> possibilitiesList = new java.util.ArrayList<>();
        possibilitiesList.addAll(java.util.Arrays.asList(1, 2));

        
        int choiceUser = io.readInt(possibilitiesList);
        // System.out.println("DEBUG choiceUser = " + choiceUser);
        
        switch (choiceUser){
            case 1:
                this.attack(other);
                System.out.println("Person2 current health: " + other.getHpactuel());
                try{
                    Thread.sleep(1000);
                }
                catch(Exception e){
                    System.err.println(e);
                }
                break;
            case 2:
                this.heal(20);
                System.out.println("Person2 current health: " + this.getHpactuel());
                try{
                    Thread.sleep(1000);
                }
                catch(Exception e){
                    System.err.println(e);
                }
                break;
            /* default:
                System.out.println("Choix invalide. Veuillez réessayer.");
                
                break; */
        }
    }
}