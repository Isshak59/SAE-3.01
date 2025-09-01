package main.java.utils;

import java.util.Scanner;

public class io {
    public String readString(String[] possibilities) {
        String choice = readString();
        while (!arrayIncludes(possibilities, choice)) {
            System.out.println("Choix invalide! Pour rappel, voici les possibilitées : " + possibilities.toString());
            choice = readString();
        }

        return choice;
    }

    public String readString() {
        try (Scanner in = new Scanner(System.in)) {
            String choice = in.nextLine();
            return choice;
        } catch (Exception e) {
            System.out.println("Il y avait une erreur : " + e.getMessage());
            return "";
        }
    }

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

    private boolean arrayIncludes(int[] possibilities, int i) {
        for (int j : possibilities) {
            if (j==i) {
                return true;
            }
        }

        return false;
    }

    private boolean arrayIncludes(String[] possibilities, String i) {
        for (String j : possibilities) {
            if (j.equals(i)) {
                return true;
            }
        }

        return false;
    }
}
