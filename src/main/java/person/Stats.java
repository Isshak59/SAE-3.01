package main.java.person;

public class Stats {
    private float damage;
    private float health;
    private float defense;
    private float dodge_chance;
    private float drop_luck;

    public Stats(float damage, float health, float defense, float dodge_chance, float drop_luck) {
        this.damage = damage;
        this.health = health;
        this.defense = defense;
        this.dodge_chance = dodge_chance;
        this.drop_luck = drop_luck;
        this.drop_luck = drop_luck;
    }

    public float getDamage() {
        return damage;
    }

    public float getHealth() {
        return health;
    }

    public float getDefense() {
        return defense;
    }

    public float getDodgeChance() {
        return dodge_chance;
    }

    @Override
    public String toString() {
        return String.format("Stats{damage=%d, health=%d, defense=%d, dodge_chance=%d}",
                damage, health, defense, dodge_chance);
    }

    /**
     * Creates a copy of the current Stats object.
     * 
     * @return (Stats): A new Stats object with the same values as the current
     *         object.
     */
    public Stats copy() {
        return new Stats(damage, health, defense, dodge_chance, drop_luck);
    }

    public void setDodgeChance(float dodge_chance) {
        this.dodge_chance = dodge_chance;
    }

    public float getDropLuck() {
        return drop_luck;
    }

    public void setDamage(float damage) {
        this.damage = damage;
    }

    public void setHealth(float health) {
        this.health = health;
    }

    public void setDefense(float defense) {
        this.defense = defense;
    }

    /**
     * Adding stats to a user when he levels up
     * This method increases the stats by the given amounts.
     * 
     * @param damage       (float): Number of damage to add to the stats
     * @param health       (float): Number of health to add to the stats
     * @param defense      (float): Number of defense to add to the stats
     * @param dodge_chance (float): Number of dodge chance to add to the stats
     * @param drop_luck    (float): Number of drop luck to add to the stats
     */
    public void levelUp(double damage, double health, double defense, double dodge_chance, double drop_luck) {
        this.damage += damage;
        this.health += health;
        this.defense += defense;
        this.dodge_chance += dodge_chance;
        this.drop_luck += drop_luck;
    }
}