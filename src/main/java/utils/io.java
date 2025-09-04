package main.java.utils;

import java.util.List;
import java.util.Scanner;

import main.java.person.Boss;
import main.java.person.Enemy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;

/**
 * Classe utilitaire pour la gestion des entrées/sorties.
 */
public class io {
    private static final Scanner in = new Scanner(System.in);

    /**
     * Lit une chaîne de caractères depuis l'entrée standard en vérifiant qu'elle
     * fait partie des possibilités.
     *
     * @param possibilities Les chaînes de caractères possibles.
     * @return La chaîne de caractères lue.
     */
    public static String readString(String[] possibilities) {
        String choice = readString();
        while (!arrayIncludes(possibilities, choice)) {
            System.out.println(
                    "Choix invalide! Pour rappel, voici les possibilitées : " + Arrays.toString(possibilities));
            choice = readString();
        }

        return choice;
    }

    /**
     * Lit une chaîne de caractères depuis l'entrée standard.
     *
     * @return La chaîne de caractères lue.
     */
    public static String readString() {
        try {
            String choice = in.nextLine();
            return choice;
        } catch (Exception e) {
            System.out.println("Il y a eu une erreur : " + e.getMessage());
            return "";
        }
    }

    /**
     * Lit une chaine de caractères depuis l'entrée standard en vérifiant qu'elle fait au moins le nombre de caractères demandé
     * @param minLength Le nombre minimum de caractères
     * @return La chaîne de caractères lue.
     */
    public static String readString(int minLength) {
        String choice = readString();
        while (choice.length() < minLength) {
            System.out.println("Choix invalide! La chaîne doit faire au moins " + minLength + " caractères.");
            choice = readString();
        }
        return choice;
    }

    /**
     * Lit un entier.
     *
     * @return L'entier lu.
     */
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

    /**
     * Lit un entier depuis l'entrée standard en vérifiant qu'il fait partie des
     * possibilités.
     *
     * @param possibilities Les entiers possibles.
     * @return L'entier lu.
     */
    public static int readInt(List<Integer> possibilities) {
        int choice = readInt();

        while (!arrayIncludes(possibilities, choice)) {
            System.out.println("Choix invalide! Pour rappel, voici les possibilitées : " + possibilities.toString());
            choice = readInt();
        }

        return choice;
    }

    /**
     * Efface le terminal.
     */
    public static void clearTerminal() {
        for (int i = 0; i < 100; i++) {
            System.out.println();
        }
    }

    /**
     * Affiche une ligne
     */
    public static void printLine() {
        System.out.println("---------------------------------------------------------------------------");
    }

    /**
     * Affiche le contenu d'un fichier CSV.
     * 
     * @param cheminFichier
     */
    public static void printCSV(String cheminFichier) {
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

    /**
     * Affiche un fichier .txt ligne par ligne
     * 
     * @param possibilities
     * @param i
     */
    public static void printTXT(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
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

    public static void printDelayedTXT(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                System.out.println(ligne);
                wait(10);
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }
    }

    /**
     * renvois un fichier .txt ligne par ligne
     * 
     * @param possibilities
     * @param i
     */
    public static String readFile(String path) {
        String ret = "";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                ret += ligne;
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }
        return ret;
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

    public static void printMultiEnemies(List<Enemy> enemies) {
        List<List<String>> enemyStats = new ArrayList<>();
        // for (Enemy enemy : enemies) {
        // String content = enemy.getAsciiContent();
        // System.out.println("[DEBUG] reading content");
        // enemyStats.add(new ArrayList<>());
        // for (String line : content.split("\n")) {
        // enemyStats.get(enemyStats.size() - 1).add(line);
        // }
        // }

        // for (Enemy enemy : enemies) {
        // enemyStats.add(new ArrayList<>());
        // for (String line : enemy.getAsciiContent().split("\n")) {
        // enemyStats.get(enemyStats.size() - 1).add(line);
        // }
        // }
        for (Enemy enemy : enemies) {
            enemyStats.add(new ArrayList<>());
            for (String stat : enemy.toString().split("\n")) {
                enemyStats.get(enemyStats.size() - 1).add(stat);
            }
        }

        for (Enemy enemy : enemies) {
            enemy.afficher();
        }
        for (int line = 0; line < enemyStats.get(0).size(); line++) {
            for (int col = 0; col < enemyStats.size(); col++) {
                System.out.print(enemyStats.get(col).get(line) + "\t\t");
            }
            System.out.println();
        }
    }

    /**
     * Affiche un prompt "appuyez sur entrée pour continuer..."
     */
    public static void promptEnter() {
        promptEnter("\nAppuyez sur entrée pour continuer...");
    }

    /**
     * Affiche un prompt avec un message personnalisé
     * @param s
     */
    public static void promptEnter(String s){
        System.out.println(s);
        io.readString();
    }

    public static void wait(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void delayedPrint(String message, int delay) {
        delayedPrint(message, delay, Couleur.RESET);
    }

    public static void delayedPrint(String message, int delay, String color) {
        if (message.length() > 0) {
            for (int i=0; i < message.length(); i++) {
                try {
                    if (i < message.length()-1) {
                        System.out.print(color + message.charAt(i) + Couleur.RESET);
                        Thread.sleep(delay);
                    }
                    else {
                        System.out.println(color + message.charAt(i) + Couleur.RESET);
                    }
                } catch (InterruptedException e) {
                    System.out.println("Il y a eu une erreur : " + e.getMessage());
                }
            }
        }
    }

    /**
     * Affiche un message ave un délai entre chaque lignes
     * @param message Le message à afficher
     * @param delay Le délai entre chaque ligne
     * @param color La couleur du texte
     */
    public static void lineDelayedPrint(String message, int delay, String color) {
        String[] lines = message.split("\n");
        for (String line : lines) {
            System.out.println(color + line + Couleur.RESET);
            wait(delay);
        }
    }

    /**
     * Affiche un message avec un délai entre chaque ligne en couleur par défaut
     * @param message Le message à afficher
     * @param delay Le délai entre chaque ligne
     */
    public static void lineDelayedPrint(String message, int delay) {
        lineDelayedPrint(message, delay, Couleur.RESET);
    }

    public static String bubbleString(String message) {
        String bubbleStart = "" + //
                        "            && \n" + //
                        "            &&&& \n" + //
                        "            && &&& \n" + //
                        "     &&&&&&&&&   &&&";
        String singleChar = "&";
        int messageLength = message.length()-7; //-7 pour compenser le " &&&&& " ajouté avant et après le message

        StringBuilder bubbleContent = new StringBuilder();
        bubbleContent.append(bubbleStart);

        // Le dessus de la bulle
        for (int i = 0; i < messageLength; i++) {
            bubbleContent.append(singleChar);
        }

        // Ligne 1
        bubbleContent.append("\n  ");
        bubbleContent.append(singleChar.repeat(3));
        bubbleContent.append(" ".repeat(message.length() + 8));
        bubbleContent.append(singleChar.repeat(3));

        // Ligne 2
        bubbleContent.append("\n ");
        bubbleContent.append(singleChar.repeat(2));
        bubbleContent.append(" ".repeat(message.length() + 12));
        bubbleContent.append(singleChar.repeat(2));

        // Ligne 3
        bubbleContent.append("\n");
        bubbleContent.append(singleChar.repeat(2));
        bubbleContent.append(" ".repeat(message.length() + 14));
        bubbleContent.append(singleChar.repeat(2));

        // Ligne 4 (avec le message)
        bubbleContent.append("\n");
        bubbleContent.append(singleChar.repeat(2));
        bubbleContent.append(" ".repeat(7));
        bubbleContent.append(message);
        bubbleContent.append(" ".repeat(7));
        bubbleContent.append(singleChar.repeat(2));

        // Ligne 5
        bubbleContent.append("\n");
        bubbleContent.append(singleChar.repeat(2));
        bubbleContent.append(" ".repeat(message.length() + 14));
        bubbleContent.append(singleChar.repeat(2));

        // Ligne 6
        bubbleContent.append("\n ");
        bubbleContent.append(singleChar.repeat(2));
        bubbleContent.append(" ".repeat(message.length() + 12));
        bubbleContent.append(singleChar.repeat(2));

        // Ligne 7
        bubbleContent.append("\n  ");
        bubbleContent.append(singleChar.repeat(3));
        bubbleContent.append(" ".repeat(message.length() + 8));
        bubbleContent.append(singleChar.repeat(3));

        // Ligne 8
        bubbleContent.append("\n     ");
        bubbleContent.append(singleChar.repeat(messageLength+15));

        return bubbleContent.toString();
    }

}
