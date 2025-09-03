package main.java.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Dice { // t'adore les jeux de rôle et le lancé de dé
    private static final Random rand = new Random();

    // Lancer un nombre entre min et max inclus
    public static int roll(int min, int max) {
        return rand.nextInt(max - min + 1) + min;
    }

    // Lancer un seul dé de X faces (ex: 6 pour un d6, 20 pour un d20)
    public static int roll(int faces) {
        return rand.nextInt(faces) + 1;
    }

    // Lancer plusieurs dés (résultat total)
    public static int rollMultiple(int faces, int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += roll(faces);
        }
        return total;
    }

    // Lancer plusieurs dés et renvoyer la liste des résultats
    public static List<Integer> rollMultipleList(int faces, int count) {
        List<Integer> results = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            results.add(roll(faces));
        }
        return results;
    }

    // Exemple : un d20 avec critique sur 20
    public static boolean critical(int faces, int critValue) {
        return roll(faces) == critValue;
    }
}
