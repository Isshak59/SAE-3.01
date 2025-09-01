package main.java.utils;

import java.util.List;
import java.util.Scanner;
import java.util.Arrays;

public class io {
    private static final Scanner in = new Scanner(System.in);

    public static String readString(String[] possibilities) {
        String choice = readString();
        while (!arrayIncludes(possibilities, choice)) {
            System.out.println("Choix invalide! Pour rappel, voici les possibilitées : " + Arrays.toString(possibilities));
            choice = readString();
        }

        return choice;
    }

    public static String readString() {
        try {
            String choice = in.nextLine();
            return choice;
        } catch (Exception e) {
            System.out.println("Il y avait une erreur : " + e.getMessage());
            return "";
        }
    }

    public static int readInt() {
        try {
            int choice = in.nextInt();
            in.nextLine(); // consume newline
            return choice;
        } catch (Exception e) {
            System.out.println("Il y avait une erreur : " + e.getMessage());
            in.nextLine(); // clear invalid input
            return -1;
        }
    }

    public static int readInt(List<Integer> possibilities) {
        int choice = readInt();

        while (!arrayIncludes(possibilities, choice)) {
            System.out.println("Choix invalide! Pour rappel, voici les possibilitées : " + possibilities.toString());
            choice = readInt();
        }

        return choice;
    }

    private static boolean arrayIncludes(List<Integer> possibilities, int i) {
        for (int j : possibilities) {
            if (j == i) {
                return true;
            }
        }

        return false;
    }

    private static boolean arrayIncludes(String[] possibilities, String i) {
        for (String j : possibilities) {
            if (j.equals(i)) {
                return true;
            }
        }

        return false;
    }
}
