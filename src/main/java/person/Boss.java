package main.java.person;

import java.util.ArrayList;
import java.util.List;

public class Boss extends Person {
    // private final String[] allowedStatsToAdd = { "Health", "Damage", "Defense",
    // "Dodge_Chance", "Drop_Luck" };
    private final double SPELL_DROP_LUCK = 2;

    private Stats statistique;
    private int points;
    private List<Spell> spells = new ArrayList<Spell>();

    Boss(int hpmax, int niveau, Stats statistique) {
        super("BOSS [WIP AUTORISER L'USER DE METTRE LE SIEN]", hpmax, niveau, statistique);
    }

    public Stats getStatistique() {
        return statistique;
    }

    public void setStatistique(Stats statistique) {
        this.statistique = statistique;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void setExperience(int experience) {
        int currentLvl = super.getNiveau();
        super.setExperience(experience);
        if (currentLvl != super.getNiveau()) {
            // add points when lvl up
            points += super.getNiveau() - currentLvl;
            // random number between 0 and 100
            int randomSpellIndex = (int) (Math.random() * 100);
            if (randomSpellIndex < SPELL_DROP_LUCK) {
                // add a spell (jsp comment ca marche zbi)
                SpellType random_spell = SpellType.values()[(int) (Math.random() * SpellType.values().length)];
                spells.add(new Spell(random_spell));
            }
        }
    }

    public boolean addStat(int amount, String name) throws IllegalStateException, IllegalArgumentException {
        if (statistique == null) {
            throw new IllegalStateException("Statistique is not initialized");
        }
        boolean canUp = this.points >= amount;
        if (canUp) {
            this.points -= amount;
            switch (name) {
                case "Health":
                    statistique.setHealth(statistique.getHealth() + amount);
                    break;
                case "Damage":
                    statistique.setDamage(statistique.getDamage() + amount);
                    break;
                case "Defense":
                    statistique.setDefense(statistique.getDefense() + amount);
                    break;
                case "Dodge_Chance":
                    statistique.setDodgeChance(statistique.getDodgeChance() + amount);
                    break;
                case "Drop_Luck":
                    statistique.setDropLuck(statistique.getDropLuck() + amount);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid stat name: " + name);
            }
        }
        return canUp;
    }

}
