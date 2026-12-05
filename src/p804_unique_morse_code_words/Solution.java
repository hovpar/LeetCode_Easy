package p804_unique_morse_code_words;

import java.util.HashSet;
import java.util.Set;

class Solution {

    private static final String[] MORSE_CODES = { ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---",
            "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-", "..-", "...-", ".--", "-..-", "-.--",
            "--.." };

    public int uniqueMorseRepresentations(String[] words) {

        Set<String> uniqueRepresentations = new HashSet<>();
        for (String word : words) {

            StringBuilder morseWord = new StringBuilder();
            for (char ch : word.toCharArray()) {
                morseWord.append(MORSE_CODES[ch - 'a']);
            }

            uniqueRepresentations.add(morseWord.toString());

        }

        return uniqueRepresentations.size();
    }
}
