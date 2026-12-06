package p806_number_of_lines_to_write_string;

class Solution {
    public int[] numberOfLines(int[] widths, String s) {
        int lineCount = 1;
        int currentLineWidth = 0;

        for (int i = 0; i < s.length(); i++) {
            int characterWidth = widths[s.charAt(i) - 'a'];

            if (currentLineWidth + characterWidth > 100) {
                lineCount++;
                currentLineWidth = characterWidth;
            } else {
                currentLineWidth += characterWidth;
            }
        }

        return new int[]{lineCount, currentLineWidth};
    }
}
