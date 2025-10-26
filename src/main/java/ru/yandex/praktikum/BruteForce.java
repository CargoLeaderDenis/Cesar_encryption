package ru.yandex.praktikum;

public class BruteForce {
    public static String decryptByBruteForce(String encryptedText, char[] alphabet) {
        StringBuilder bestResult = new StringBuilder();
        int bestScore = Integer.MAX_VALUE;

        for (int shift = 0; shift < alphabet.length; shift++) {
            Cipher cipher = new Cipher(alphabet);
            String decrypted = cipher.decrypt(encryptedText, shift);
            int score = scoreText(decrypted);
            if (score < bestScore) {
                bestScore = score;
                bestResult.setLength(0);
                bestResult.append(decrypted);
            }
        }
        return bestResult.toString();
    }

    private static int scoreText(String text) {
        int score = 0;
        for (char c : text.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ' && c != '.' && c != ',' && c != '!' && c != '?' && c != ':' && c != ';' && c != '"' && c != '\'' && c != '«' && c != '»') {
                score++;
            }
        }
        return score;
    }
}