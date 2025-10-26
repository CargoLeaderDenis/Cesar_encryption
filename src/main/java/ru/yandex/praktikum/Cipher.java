package ru.yandex.praktikum;

import java.util.HashMap;
import java.util.Map;

public class Cipher {
    private final char[] alphabet;
    private final Map<Character, Integer> charToIndex;

    public Cipher(char[] alphabet) {
        this.alphabet = alphabet;
        this.charToIndex = new HashMap<>();
        for (int i = 0; i < alphabet.length; i++) {
            charToIndex.put(alphabet[i], i);
        }
    }

    public String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        shift = shift % alphabet.length;
        for (char c : text.toCharArray()) {
            Integer index = charToIndex.get(c);
            if (index != null) {
                int newIndex = (index + shift) % alphabet.length;
                result.append(alphabet[newIndex]);
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public String decrypt(String text, int shift) {
        return encrypt(text, alphabet.length - (shift % alphabet.length));
    }
}
