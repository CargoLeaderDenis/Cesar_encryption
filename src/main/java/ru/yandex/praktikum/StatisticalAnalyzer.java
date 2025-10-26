package ru.yandex.praktikum;

import java.util.HashMap;
import java.util.Map;

public class StatisticalAnalyzer {
    public static String decryptByStatisticalAnalysis(String encryptedText, String representativeText, char[] alphabet) {
        Map<Character, Double> refFreq = calculateFrequencies(representativeText);
        double bestScore = Double.MAX_VALUE;
        String bestResult = "";

        for (int shift = 0; shift < alphabet.length; shift++) {
            Cipher cipher = new Cipher(alphabet);
            String decrypted = cipher.decrypt(encryptedText, shift);
            Map<Character, Double> decryptedFreq = calculateFrequencies(decrypted);

            double score = compareFrequencies(refFreq, decryptedFreq);
            if (score < bestScore) {
                bestScore = score;
                bestResult = decrypted;
            }
        }
        return bestResult;
    }

    private static Map<Character, Double> calculateFrequencies(String text) {
        Map<Character, Integer> counts = new HashMap<>();
        int total = 0;

        for (char c : text.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
            total++;
        }

        Map<Character, Double> frequencies = new HashMap<>();
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            frequencies.put(entry.getKey(), entry.getValue() / (double) total);
        }
        return frequencies;
    }

    private static double compareFrequencies(Map<Character, Double> refFreq, Map<Character, Double> testFreq) {
        double score = 0.0;
        for (Map.Entry<Character, Double> entry : refFreq.entrySet()) {
            char c = entry.getKey();
            double refValue = entry.getValue();
            double testValue = testFreq.getOrDefault(c, 0.0);
            score += Math.abs(refValue - testValue);
        }
        return score;
    }
}
