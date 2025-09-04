package main.java.utils;
public class Couleur {
    
    public static final String RESET = "\u001B[0m";
    public static final String NOIR = "\u001B[30m";
    public static final String ROUGE = "\u001B[31m";
    public static final String VERT = "\u001B[32m";
    public static final String JAUNE = "\u001B[33m";
    public static final String BLEU = "\u001B[34m";
    public static final String VIOLET = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String BLANC = "\u001B[37m";

    public static void printRouge(String texte) {
        System.out.println(ROUGE + texte + RESET);
    }

    public static void printVert(String texte) {
        System.out.println(VERT + texte + RESET);
    }

    public static void printJaune(String texte) {
        System.out.println(JAUNE + texte + RESET);
    }

    public static void printBleu(String texte) {
        System.out.println(BLEU + texte + RESET);
    }

    public static void printViolet(String texte) {
        System.out.println(VIOLET + texte + RESET);
    }

    public static void printCyan(String texte) {
        System.out.println(CYAN + texte + RESET);
    }

    public static void printBlanc(String texte) {
        System.out.println(BLANC + texte + RESET);
    }

    public static void print(String texte, String couleur) {
        System.out.println(couleur + texte + RESET);
    }
}
