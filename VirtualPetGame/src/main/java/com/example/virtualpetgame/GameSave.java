package com.example.virtualpetgame;

import java.io.*;
import java.util.List;

public class GameSave {
    private static final String SAVE_FILE = "C:/Users/Zaland Laptops/Documents/Java/Final project/VirtualPetGame/virtualpet_save.ser";

    public static void saveGame(User user) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
            oos.writeObject(user);
            System.out.println("Game saved successfully!");
        } catch (IOException e) {
            System.err.println("Failed to save game: " + e.getMessage());
        }
    }

    public static User loadGame() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_FILE))) {
            User user = (User) ois.readObject();
            System.out.println("Game loaded successfully!");
            return user;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Failed to load game: " + e.getMessage());
            return null;
        }
    }
}