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
            System.out.println("Il y avait une erreur : " + e.getMessage());
            return "";
        }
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
                System.out.print(enemyStats.get(col).get(line) + "\t");
            }
            System.out.println();
        }
    }

    /**
     * Affiche un prompt "appuyez sur entrée pour continuer..."
     */
    public static void promptEnter() {
        System.out.println("Appuyez sur entrée pour continuer...");
        io.readString();
    }

    public record SaveData(Boss player, long creationDate, long editDate) {
    }

    /**
     * Create a vec of saveData.
     * 
     * @return List<SaveData> all saved data
     */
    public static List<SaveData> createSaveDataVec() {
        List<SaveData> saveDataList = new ArrayList<>();
        List<Boss> saves = getSaves();
        List<HashMap<Date, Date>> saveDates = getLastSaveDates();
        for (int i = 0; i < saves.size(); i++) {
            Boss player = saves.get(i);
            HashMap<Date, Date> dates = saveDates.get(i);
            Date creationDate = (Date) dates.keySet().toArray()[0];
            Date editDate = dates.get(creationDate);
            saveDataList.add(new SaveData(player, creationDate.getTime(), editDate.getTime()));
        }
        return saveDataList;
    }

    public static void saveGame(long currentTime, Boss player) {
        savePlayer(currentTime, player);
    }

    private static void savePlayer(long currentTime, Boss player) {
        String path = "./ressources/saves/player_save-" + currentTime + ".dat";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            new File(path).getParentFile().mkdirs();
            // create the file before read it
            new File(path).createNewFile();
            ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(path));
            stream.writeObject(player);
            stream.close();
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde de la partie : " + e.getMessage());
        }
    }

    /**
     * 
     * @return list of all saved players
     */
    public static List<Boss> getSaves() {
        List<Boss> saves = new ArrayList<>();
        File folder = new File("./ressources/saves/");
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".dat"));
        if (files != null) {
            for (File file : files) {
                try (ObjectInputStream stream = new ObjectInputStream(new FileInputStream(file))) {
                    Boss player = (Boss) stream.readObject();
                    saves.add(player);
                } catch (IOException | ClassNotFoundException e) {
                    System.out.println("Erreur lors de la lecture de la sauvegarde : " + e.getMessage());
                }
            }
        }
        return saves;
    }

    /**
     * @return date hashMap with key the date of creation and value the date of last
     *         modification
     */
    public static List<HashMap<Date, Date>> getLastSaveDates() {
        List<HashMap<Date, Date>> saveDates = new ArrayList<>();
        File folder = new File("./ressources/saves/");
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".dat"));
        if (files != null) {
            for (File file : files) {
                HashMap<Date, Date> saveData = new HashMap<>();
                String tsString = file.getName().split("-")[1].split(".")[0];
                Date ts = new Date(Long.parseLong(tsString));
                saveData.put(ts, new Date(file.lastModified()));
                saveDates.add(saveData);
            }
        }
        return saveDates;
    }

    /**
     * Load a save from a string path
     * 
     * @param filePath
     * @return
     */
    public static Boss loadSave(String filePath) {
        try (ObjectInputStream stream = new ObjectInputStream(new FileInputStream(filePath))) {
            return (Boss) stream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erreur lors du chargement de la sauvegarde : " + e.getMessage());
            return null;
        }
    }

    /**
     * Delete a save file.
     * 
     * @param filePath The path of the save file to delete.
     */
    public static void deleteSave(String filePath) {
        File file = new File(filePath);
        if (file.delete()) {
            System.out.println("Sauvegarde supprimée avec succès.");
        } else {
            System.out.println("Échec de la suppression de la sauvegarde.");
        }
    }
}
