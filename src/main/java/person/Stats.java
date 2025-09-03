package main.java.person;

import java.io.Serializable;

public class Stats implements Serializable {
    private double damage;
    private double healing;
    private double defense;
    private double dodge_chance;
    private double drop_luck;

    public Stats() {
    }

    public Stats(double damage, double healing, double defense, double dodge_chance, double drop_luck) {
        this.damage = damage;
        this.healing = healing;
        this.defense = defense;
        this.dodge_chance = dodge_chance;
        this.drop_luck = drop_luck;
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

    public double getDodgeChance() {
        return dodge_chance;
    }

    /*
     * @Override
     * public String toString() {
     * return
     * String.format("Stats{damage=%d, health=%d, defense=%d, dodge_chance=%d}",
     * damage, health, defense, dodge_chance);
     * }
     */
    @Override
    public String toString() {
        return "\n--- STATISTIQUES ---" +
                "\nDégâts       : " + (damage) +
                "\nVie rendu    : " + (healing) +
                "\nDéfense      : " + (defense) +
                "\nEsquive      : " + (Math.round(dodge_chance * 100) / 10.0) + "%" + // converti en pourcentage car
                                                                                      // c'est mieux
                "\nChance Loot  : " + (Math.round(drop_luck * 100) / 10.0) + "%" +
                "\n--------------------";
    }

    /**
     * Creates a copy of the current Stats object.
     * 
     * @return (Stats): A new Stats object with the same values as the current
     *         object.
     */
    public Stats copy() {
        return new Stats(damage, healing, defense, dodge_chance, drop_luck);
    }

    public void setDodgeChance(double dodge_chance) {
        this.dodge_chance = dodge_chance;
    }

    public double getDropLuck() {
        return drop_luck;
    }

    public void setDropLuck(double drop_luck) {
        this.drop_luck = drop_luck;
    }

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
        this.dodge_chance += dodge_chance;
        this.drop_luck += drop_luck;
    }

}