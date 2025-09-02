package main.java;

import main.java.utils.io;

public class Story {
    private static final String STORY = io.readFile("./ressources/Story.txt");

    public static void afficheStory() {
        int taille = 100;

        // Ligne superieure du cadre
        System.out.print("+");
        for (int i = 0; i < taille + 2; i++) {
            System.out.print("-");
        }
        System.out.print("+");

        // Contenu du cadre
        for (int i = 0; i < (STORY.length() + taille - 1) / taille; i++) {
            int start = i * taille;
            int end = Math.min(start + taille, STORY.length());
            String line = STORY.substring(start, end);

            System.out.print("\n| " + line);
            for (int j = 0; j < taille - line.length(); j++) {
                System.out.print(" ");
            }
            System.out.print(" |");
        }

        // Ligne inferieure du cadre
        System.out.print("\n+");
        for (int i = 0; i < taille + 2; i++) {
            System.out.print("-");
        }
        System.out.print("+");
    }

    public static void main(String[] args) {
        System.out.println("\n");
        afficheStory();
        System.out.println("\n");
    }
}
