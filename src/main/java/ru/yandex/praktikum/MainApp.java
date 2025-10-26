package ru.yandex.praktikum;

import java.util.Scanner;

public class MainApp {
    private static final char[] ALPHABET = {'а', 'б', 'в', 'г', 'д', 'е', 'ж', 'з', 'и', 'й', 'к', 'л', 'м', 'н',
            'о', 'п', 'р', 'с', 'т', 'у', 'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы',
            'ь', 'э', 'ю', 'я', '.', ',', '«', '»', '"', '\'', ':', '!', '?', ' '};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cipher cipher = new Cipher(ALPHABET);
        boolean running = true;

        while (running) {
            System.out.println("\nCaesar Cipher Menu:");
            System.out.println("1. Encrypt file");
            System.out.println("2. Decrypt file with key");
            System.out.println("3. Decrypt file with brute force");
            System.out.println("4. Decrypt file with statistical analysis");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleEncrypt(scanner, cipher);
                    break;
                case "2":
                    handleDecrypt(scanner, cipher);
                    break;
                case "3":
                    handleBruteForce(scanner);
                    break;
                case "4":
                    handleStatisticalAnalysis(scanner);
                    break;
                case "5":
                case "exit":
                    running = false;
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-5 or 'exit'.");
            }
        }
        scanner.close();
    }

    private static void handleEncrypt(Scanner scanner, Cipher cipher) {
        try {
            System.out.print("Enter input file path: ");
            String inputFile = scanner.nextLine().trim();
            Validator.validateFile(inputFile, "input");

            System.out.print("Enter output file path: ");
            String outputFile = scanner.nextLine().trim();
            Validator.validateOutputFile(outputFile);

            System.out.print("Enter encryption key (0-" + (ALPHABET.length - 1) + "): ");
            int key = Integer.parseInt(scanner.nextLine().trim());
            Validator.validateKey(key, ALPHABET.length);

            String text = FileManager.readFile(inputFile);
            String encrypted = cipher.encrypt(text, key);
            FileManager.writeFile(encrypted, outputFile);
            System.out.println("Encryption completed successfully");
        } catch (Exception e) {
            System.err.println("Error during encryption: " + e.getMessage());
        }
    }

    private static void handleDecrypt(Scanner scanner, Cipher cipher) {
        try {
            System.out.print("Enter input file path: ");
            String inputFile = scanner.nextLine().trim();
            Validator.validateFile(inputFile, "input");

            System.out.print("Enter output file path: ");
            String outputFile = scanner.nextLine().trim();
            Validator.validateOutputFile(outputFile);

            System.out.print("Enter decryption key (0-" + (ALPHABET.length - 1) + "): ");
            int key = Integer.parseInt(scanner.nextLine().trim());
            Validator.validateKey(key, ALPHABET.length);

            String text = FileManager.readFile(inputFile);
            String decrypted = cipher.decrypt(text, key);
            FileManager.writeFile(decrypted, outputFile);
            System.out.println("Decryption completed successfully");
        } catch (Exception e) {
            System.err.println("Error during decryption: " + e.getMessage());
        }
    }

    private static void handleBruteForce(Scanner scanner) {
        try {
            System.out.print("Enter input file path: ");
            String inputFile = scanner.nextLine().trim();
            Validator.validateFile(inputFile, "input");

            System.out.print("Enter output file path: ");
            String outputFile = scanner.nextLine().trim();
            Validator.validateOutputFile(outputFile);

            String text = FileManager.readFile(inputFile);
            String decrypted = BruteForce.decryptByBruteForce(text, ALPHABET);
            FileManager.writeFile(decrypted, outputFile);
            System.out.println("Brute force decryption completed successfully");
        } catch (Exception e) {
            System.err.println("Error during brute force decryption: " + e.getMessage());
        }
    }

    private static void handleStatisticalAnalysis(Scanner scanner) {
        try {
            System.out.print("Enter input file path: ");
            String inputFile = scanner.nextLine().trim();
            Validator.validateFile(inputFile, "input");

            System.out.print("Enter output file path: ");
            String outputFile = scanner.nextLine().trim();
            Validator.validateOutputFile(outputFile);

            System.out.print("Enter representative file path (optional, press Enter to skip): ");
            String repFile = scanner.nextLine().trim();
            String decrypted;
            String text = FileManager.readFile(inputFile);

            if (!repFile.isEmpty()) {
                Validator.validateFile(repFile, "representative");
                String repText = FileManager.readFile(repFile);
                decrypted = StatisticalAnalyzer.decryptByStatisticalAnalysis(text, repText, ALPHABET);
            } else {
                decrypted = BruteForce.decryptByBruteForce(text, ALPHABET);
            }

            FileManager.writeFile(decrypted, outputFile);
            System.out.println("Statistical decryption completed successfully");
        } catch (Exception e) {
            System.err.println("Error during statistical decryption: " + e.getMessage());
        }
    }
}
