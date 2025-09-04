package main.java.person;

import java.io.Serializable;

import main.java.utils.Couleur;
import main.java.utils.Dice;
import main.java.utils.io;

public class Person implements Serializable {
    private final double LEVELUP_DAMAGE = 5.0;
    private final double LEVELUP_HEALTH = 10.0;
    private final double LEVELUP_DEFENSE = 3.0;
    private final double LEVELUP_DODGE_CHANCE = 1.0;
    private final double LEVELUP_DROP_LUCK = 0.5;
    private final double HEAL_PERCENTAGE = 0.2;

    private String name;
    private Stats statistique;
    private double hpmax;
    protected double hp;
    private int niveau;
    private double experience;
    private boolean alive = true;
    private int healCooldown;
    private int lastHealWave = 0;

    public Person() {
    }

    public Person(String name, int hpmax, int niveau, Stats statistique) {
        this.name = name;
        this.hpmax = hpmax;
        this.hp = hpmax;
        this.niveau = niveau;
        this.experience = (niveau * (niveau + 10)) / 2;
        this.statistique = statistique;
        this.healCooldown = 3; // Cooldown de 3 vagues avant de pouvoir se soigner à nouveau
    }

    public String getName() {
        return name;
    }

    public boolean isAlive() {
        return alive;
    }

    public Stats getStatistique() {
        return statistique;
    }

    public String getStatsToString() {
        return (statistique.toString() +
                "\nHP\t: [" + hp + "/" + hpmax + "]" +
                "\nNiveau\t: " + niveau +
                "\nExp\t: " + experience +
                "\n--------------------");
    }

    public void setStatistique(Stats statistique) {
        this.statistique = statistique;
    }

    public double getHpmax() {
        return hpmax;
    }

    public void setHpmax(double hpmax) {
        this.hpmax = hpmax;
    }

    public double getHp() {
        return hp;
    }

    public void setHp(double hp) {
        this.hp = hp;
    }

    public int getNiveau() {
        return this.niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    public double getExperience() {
        return this.experience;
    }

    /**
     * Sets the experience points for the character and checks for level up.
     * 
     * @param experience The amount of experience to set.
     */
    public void setExperience(double experience) {
        this.experience = experience;
        // System.out.println("Experience set to: " + experience);
        if (this.experience >= this.niveau) {
            this.experience -= this.niveau;
            this.levelUp(LEVELUP_DAMAGE + this.niveau * 2 , LEVELUP_HEALTH * this.niveau, LEVELUP_DEFENSE + this.niveau * 2,
                    LEVELUP_DODGE_CHANCE + this.niveau * 2, LEVELUP_DROP_LUCK + this.niveau * 2);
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
        this.niveau++;
    }

    /**
     * Attacks the specified target.
     * 
     * @param target The target to attack.
     */
    public void attack(Person target) {
        double damage = this.statistique.getDamage() + Dice.roll(12);
        this.attack(target, damage);
    }

    /**
     * Attack the specified target with a specific amount of damage.
     * 
     * @param target The target to attack.
     * @param damage The amount of damage to deal.
     */
    public void attack(Person target, double damage) {
        io.delayedPrint("🗡️ " + this.getName() + " a essayé d'infliger " + damage + " de dégâts", 10, Couleur.JAUNE);
        io.wait(500);
        target.takeDamage(damage);
    }

    /**
     * Takes damage from an attack.
     * 
     * @param damage The amount of damage to take.
     */
    public void takeDamage(double damage) {
        double actualDamage = Math.max(0, damage - this.statistique.getDefense());
        this.hp -= actualDamage;
        if (this instanceof main.java.person.Enemy) {
            io.delayedPrint("🛡️ " + this.getName() + " a pris " + Math.round(actualDamage) + " de dégâts", 10, Couleur.VERT);
        } else {
            io.delayedPrint("❤️ " + this.getName() + " a pris " + Math.round(actualDamage) + " de dégâts", 10, Couleur.ROUGE);
        }
        io.wait(500);
        if (this.hp <= 0) {
            this.alive = false;
            this.hp = 0;
        }
    }

    public void kill() {
        this.alive = false;
    }

    /**
     * NE PAS UTILISER CE HEAL
     * Ce heal ne prends pas en compte le cooldown
     * 
     * @param amount
     */
    private void heal() {
        int amount = (int) (hpmax * HEAL_PERCENTAGE);
        hp += amount;
        if (hp > hpmax) {
            hp = hpmax;
        }
    }

    /**
     * UTILISE CE HEAL ET PAS L'AUTRE
     * Ce heal prends en compte le cooldown
     * 
     * @param currentWave
     * @param healAmount
     */
    public void heal(int currentWave) {
        if (currentWave >= lastHealWave + healCooldown) {
            heal();
            lastHealWave = currentWave;
            System.out.println(getName() + " s'est soigné de " + (int) (hpmax * HEAL_PERCENTAGE) + " PV !");
        } else {
            System.out.println(getName() + " doit attendre " + (lastHealWave + healCooldown - currentWave)
                    + " tours avant de se soigner à nouveau.");
        }
    }
}