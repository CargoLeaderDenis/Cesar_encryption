package ru.yandex.praktikum;

import java.nio.file.Files;
import java.nio.file.Paths;

public class Validator {
    public static void validateKey(int key, int alphabetSize) throws Exception {
        if (key < 0 || key >= alphabetSize) {
            throw new Exception("Key must be between 0 and " + (alphabetSize - 1));
        }
    }

    public static void validateFile(String filePath, String paramName) throws Exception {
        if (!FileManager.isFileExists(filePath)) {
            throw new Exception("File does not exist: " + filePath);
        }
    }

    public static void validateOutputFile(String filePath) throws Exception {
        try {
            Files.createDirectories(Paths.get(filePath).getParent());
        } catch (Exception e) {
            throw new Exception("Invalid output file path: " + filePath);
        }
    }
}
