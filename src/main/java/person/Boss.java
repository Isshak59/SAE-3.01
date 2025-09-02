package main.java.person;

public class Boss extends Person {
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
}
