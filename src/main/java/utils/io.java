package main.java.utils;

import java.util.Scanner;

public class io {
    public int readInt() {
        try (Scanner in = new Scanner(System.in)) {
            int choice = in.nextInt();
            return choice;
        } catch (Exception e) {
            System.out.println("Il y avait une erreur : " + e.getMessage());
            return -1;
        }
    }

    public int readInt(int[] possibilities) {
        int choice = readInt();

        while (!arrayIncludes(possibilities, choice)) {
            System.out.println("Choix invalide! Pour rappel, voici les possibilitées : " + possibilities.toString());
            choice = readInt();
        }
        
        return choice;
    }

    public boolean arrayIncludes(int[] possibilities, int i) {
        for (int j : possibilities) {
            if (j==i) {
                return true;
            }
        }

        return false;
    }
}
