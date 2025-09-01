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
}