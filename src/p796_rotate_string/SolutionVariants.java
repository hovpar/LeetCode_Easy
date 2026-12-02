package p796_rotate_string;

class SolutionVariants {

    interface Solver {
        boolean rotateString(String s, String goal);
    }

    //O(n^2) in the worst case
    static class BuiltInSubstringSearchSolver implements Solver {
        @Override
        public boolean rotateString(String s, String goal) {
            return s.length() == goal.length() && (s + s).contains(goal);
        }
    }

    //O(n+m)
    static class KnuthMorrisPrattSolver implements Solver {
        @Override
        public boolean rotateString(String s, String goal) {
            if (s.length() != goal.length()) {
                return false;
            }

            if (s.isEmpty()) {
                return true;
            }

            return containsKmp(s + s, goal);
        }

        private boolean containsKmp(String text, String pattern) {
            int[] lps = buildLps(pattern);

            int i = 0;
            int j = 0;

            while (i < text.length()) {
                if (text.charAt(i) == pattern.charAt(j)) {
                    i++;
                    j++;

                    if (j == pattern.length()) {
                        return true;
                    }
                } else if (j > 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }

            return false;
        }

        // Constructs the prefix table in O(n).
        // The LPS (Longest Proper Suffix) array uses O(n) additional space.
        private int[] buildLps(String pattern) {
            int[] lps = new int[pattern.length()];

            int length = 0;
            int i = 1;

            while (i < pattern.length()) {
                if (pattern.charAt(i) == pattern.charAt(length)) {
                    length++;
                    lps[i] = length;
                    i++;
                } else if (length > 0) {
                    length = lps[length - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }

            return lps;
        }
    }

}
