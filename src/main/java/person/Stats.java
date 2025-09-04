package main.java.person;

import java.io.Serializable;

public class Stats implements Serializable {
    private double damage;
    private double healing;
    private double defense;

    public Stats() {
    }

    public Stats(double damage, double healing, double defense) {
        this.damage = damage;
        this.healing = healing;
        this.defense = defense;
    }

    public double getDamage() {
        return damage;
    }

    public double getHealth() {
        return healing;
    }

    public double getDefense() {
        return defense;
    }

    @Override
    public String toString() {
        return "\n--- STATISTIQUES ---" +
                "\nDégâts       : " + (damage) +
                "\nVie rendu    : " + (healing) +
                "\nDéfense      : " + (defense) +
                "\n--------------------";
    }

    /**
     * Creates a copy of the current Stats object.
     * 
     * @return (Stats): A new Stats object with the same values as the current
     *         object.
     */
    public void setDamage(double damage) {
        this.damage = damage;
    }

    public void setHealing(double healing) {
        this.healing = healing;
    }

    public void setDefense(double defense) {
        this.defense = defense;
    }

    /**
     * Adding stats to a user when he levels up
     * This method increases the stats by the given amounts.
     * 
     * @param damage       (double): Number of damage to add to the stats
     * @param health       (double): Number of health to add to the stats
     * @param defense      (double): Number of defense to add to the stats
     * @param dodge_chance (double): Number of dodge chance to add to the stats
     * @param drop_luck    (double): Number of drop luck to add to the stats
     */
    public void levelUp(double damage, double health, double defense, double dodge_chance, double drop_luck) {
        this.damage += damage;
        this.healing += health;
        this.defense += defense;
    }

}