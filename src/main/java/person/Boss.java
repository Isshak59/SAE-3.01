package main.java.person;

public class Boss extends Person {
    // private final String[] allowedStatsToAdd = { "Health", "Damage", "Defense",
    // "Dodge_Chance", "Drop_Luck" };
    private Stats statistique;
    private int points;

    Boss(int hpmax, int niveau, Stats statistique) {
        super(hpmax, niveau, statistique);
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
