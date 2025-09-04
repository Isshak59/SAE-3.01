package main.java.person;

import main.java.utils.Couleur;
import main.java.utils.io;

public abstract class Enemy extends Person {
    private String type; // les aventuriers genre guerrier , soigneur , tank et le reste je sais pas
    private String asciiPath; // Le chemin vers le fichier ASCII de l'ennemi

    // Constructeur qui utilise le constructeur de Personnage
    public Enemy(String type, int hpmax, int niveau, Stats statistiques, String asciiPath) {
        super(type.toUpperCase(), hpmax, niveau, statistiques);
        this.type = type;
        this.asciiPath = asciiPath;
    }

    public Enemy(String type, int hpmax, int niveau, Stats statistiques) {
        this(type, hpmax, niveau, statistiques, "ressources/enemies/" + type + ".txt");
    }

    // Getter et Setter du type d'ennemi
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    /*
     * c'est vraiment l'ennemi basique. faudra ajouter d'autres truc mais ça sera
     * plus la gestion des attaques et des sorts je sais pas
     * 
     */

    @Override
    public String toString() {
        return "\n=== ENNEMI ===" +
                "\nType        : " + type +
                "\nNiveau      : " + getNiveau() +
                "\nHP          : " + getHp() + " / " + getHpmax() +
                "\nExpérience  : " + getExperience() +
                "\nStatistiques: " + getStatistique() +
                "\n==============\n";
    }

    public String getAsciiContent() {
        return io.readFile(asciiPath);
    }

    /**
     * Affiche l'ennemi avec son Ascii Art
     */
    public void afficher() {
        io.printDelayedTXT(asciiPath);
    }

    public void act(int currentWave, Person target) {
        if (getHp() < getHpmax() * 0.4) {
            heal(currentWave);
        } else {
            attack(target);
        }
    }

    public String smallToString() {
        return getName() + " :\t ❤️  " + getHp() + "/" + getHpmax() + " | ⚔️  " + getStatistique().getDamage()
                + " | 🛡️  " + getStatistique().getDefense() + " | ⭐ " + getExperience();
    }

}
