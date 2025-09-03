package main.java.utils;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import main.java.errors.NoSaveFoundException;
import main.java.person.Boss;

public class Saves {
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
        // System.err.println("[DEBUG] Creating the vec");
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
        // System.out.println("[DEBUG] Loading saves...");
        // System.out.println("[DEBUG] Found " + (files != null ? files.length : 0) + " save files.");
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
        // System.out.println("[DEBUG] Loaded " + saves.size() + " saves.");
        return saves;
    }

    /**
     * @return date hashMap with key the date of creation and value the date of last
     *         modification
     */
    public static List<HashMap<Date, Date>> getLastSaveDates() {
        // System.out.println("[DEBUG] Loading save dates...");
        List<HashMap<Date, Date>> saveDates = new ArrayList<>();
        File folder = new File("./ressources/saves/");
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".dat"));
        // System.out.println("[DEBUG] Found " + (files != null ? files.length : 0) + " save files.");
        if (files != null) {
            // System.out.println("[DEBUG] Loading save dates...");
            for (File file : files) {
                HashMap<Date, Date> saveData = new HashMap<>();
                // System.out.println("[DEBUG] Loading save data from file: " + file.getName());
                // System.out.println("[DEBUG] Loading ts: " + file.getName().split("-")[1].replace(".dat", ""));
                String tsString = file.getName().split("-")[1].replace(".dat", "");
                // System.out.println("[DEBUG] Found timestamp: " + tsString);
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

    public static Boss choiceSave() throws NoSaveFoundException {
        List<Saves.SaveData> saves = createSaveDataVec();
        if (saves.isEmpty()) {
            System.out.println("Aucune sauvegarde disponible.");
            io.promptEnter();
            throw new NoSaveFoundException();
        }

        List<Integer> validChoices = new ArrayList<>();
        for (int i = 0; i < saves.size(); i++) {
            Saves.SaveData save = saves.get(i);
            System.out.println((i + 1) + ". " + save.player().getName() + " - Créée le : "
                    + new Date(save.creationDate()).toString() + " - Dernière modification : "
                    + new Date(save.editDate()).toString());
            validChoices.add(i + 1);
        }

        int choice = io.readInt(validChoices);
        Saves.SaveData selectedSave = saves.get(choice - 1);
        // Charger la sauvegarde
        Boss loadedBoss = selectedSave.player;
        if (loadedBoss != null) {
            System.out.println("Sauvegarde chargée avec succès : " + loadedBoss.getName());
            io.promptEnter();
            return loadedBoss;
        }
        throw new NoSaveFoundException();
    }
}
