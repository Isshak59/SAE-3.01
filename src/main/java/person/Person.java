package main.java.person;
import java.lang.Math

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
        target.takeDamage(damage);
    }

    /**
     * Takes damage from an attack.
     * 
     * @param damage The amount of damage to take.
     */
    private void takeDamage(double damage) {
        this.statistique.setHealth(this.statistique.getHealth() - damage);
        if (this.statistique.getHealth() <= 0) {
            this.alive = false;
        }
    }

    @Override
    public String toString() {
        return "\n=== ENNEMI ===" +
               "\nType        : " + type +
               "\nNiveau      : " + getNiveau() +
               "\nHP          : " + getHpactuel() + " / " + getHpmax() +
               "\nExpérience  : " + getExperience() +
               "\nStatistiques: " + getStatistique() + 
               "\n==============\n";
    }
}