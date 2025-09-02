package main.java.person;

public abstract class Enemy extends Person {
    private String type; // les aventuriers genre guerrier , soigneur , tank et le reste je sais pas

    // Constructeur qui utilise le constructeur de Personnage
    public Enemy(String type, int hpmax, int niveau, Stats statistique) {
        super(hpmax, niveau, statistique);
        this.type = type;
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
               "\nHP          : " + getHpactuel() + " / " + getHpmax() +
               "\nExpérience  : " + getExperience() +
               "\nStatistiques: " + getStatistique() + 
               "\n==============\n";
    }

}
