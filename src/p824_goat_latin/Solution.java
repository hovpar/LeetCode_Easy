package p824_goat_latin;

class Solution {
    public String toGoatLatin(String sentence) {

        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        int suffixLength = 1;

        for (String word : words) {
            if (result.length() > 0) {
                result.append(" ");
            }

            char first = word.charAt(0);

            if ("aeiouAEIOU".indexOf(first) == -1) {
                result.append(word.substring(1)).append(first);
            } else {
                result.append(word);
            }

            result.append("ma").append("a".repeat(suffixLength));
            suffixLength++;
        }

        return result.toString();
    }
}
