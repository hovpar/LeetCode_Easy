package p819_most_common_word;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {

    public String mostCommonWord(String paragraph, String[] banned) {
        Set<String> bannedWords = new HashSet<>(Arrays.asList(banned));

        Map<String, Integer> wordCounts = new HashMap<>();

        String[] words = paragraph.toLowerCase().replaceAll("[!?',;.]", " ").split("\\s+");

        String mostCommonWord = "";
        int maxCount = 0;

        for (String word : words) {
            if (bannedWords.contains(word)) {
                continue;
            }

            int count = wordCounts.getOrDefault(word, 0) + 1;
            wordCounts.put(word, count);

            if (count > maxCount) {
                maxCount = count;
                mostCommonWord = word;
            }
        }

        return mostCommonWord;
    }

}
