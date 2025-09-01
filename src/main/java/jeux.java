package main.java;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class jeux {

    public static void main(String[] args) {
        boolean encours = false;
        afficherMenu("ressources/image.csv");
        while (encours) {

        }

    }

    public static void afficherCSV(String cheminFichier) {
        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                String[] valeurs = ligne.split(",");
                for (String val : valeurs) {
                    System.out.print(val + "\t");
                }
                System.out.println();
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }
    }

    public static void afficherLigne() {
        System.out.println("---------------------------------------------------------------------------");
    }

    public static void afficherMenu(String cheminDuFichier) {
        clearTerminale();
        afficherCSV(cheminDuFichier);

        afficherLigne();
        System.out.println("                      1. Nouvelle Partie");
        System.out.println("                      2. Charger partie");
        System.out.println("                      3. Sauvegarder partie");
        System.out.println("                      4. Quitter");
        afficherLigne();

    }

    public static void clearTerminale() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}
