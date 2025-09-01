package main.java.person;


public class Personnage{
    private STAT statistique; // à changé en fonction de la classe (je sais pas que ce que t'as fais)
    private float hpmax;
    private float hpactuel;
    private int niveau;
    private float experience;
    

    public Personnage(int hpmax, int niveau, STAT statistique) {
        this.hpmax = hpmax;
        this.hpactuel =hpmax;
        this.niveau = niveau;
        this.experience= 0;
        this.statistique = statistique;
    }


    public STAT getStatistique() {
        return statistique;
    }


    public void setStatistique(STAT statistique) {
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


    public void setExperience(float experience) {
        this.experience = experience;
    }
}