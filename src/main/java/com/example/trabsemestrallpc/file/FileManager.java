package com.example.trabsemestrallpc.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Manages file operations for the Mini Pascal Lexical Analyzer.
 */
public class FileManager {

    /**
     * Opens and reads a Mini Pascal file.
     *
     * @param filePath The path to the file
     * @return The file contents as a string
     * @throws IOException if the file cannot be read
     */
    public static String openFile(String filePath) throws IOException {
        return Files.readString(Paths.get(filePath));
    }

    /**
     * Saves text to a file.
     *
     * @param filePath The path to save to
     * @param content  The content to save
     * @throws IOException if the file cannot be written
     */
    public static void saveFile(String filePath, String content) throws IOException {
        Files.writeString(Paths.get(filePath), content);
    }

    /**
     * Checks if a file exists.
     *
     * @param filePath The path to check
     * @return true if the file exists, false otherwise
     */
    public static boolean fileExists(String filePath) {
        return Files.exists(Paths.get(filePath));
    }
}
