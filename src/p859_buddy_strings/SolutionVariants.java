package p859_buddy_strings;

import java.util.Arrays;

class SolutionVariants {

    interface Solver {
        boolean buddyStrings(String s, String goal);
    }

    static class BruteForceSolver implements Solver {
        @Override
        public boolean buddyStrings(String s, String goal) {
            int n = s.length();
            if (n != goal.length()) {
                return false;
            }

            byte[] a = s.getBytes();
            byte[] b = goal.getBytes();

            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    swap(a, i, j);
                    if (Arrays.equals(a, b)) {
                        return true;
                    }
                    swap(a, i, j);
                }
            }
            return false;
        }

        private void swap(byte[] w, int i, int j) {
            byte tmp = w[i];
            w[i] = w[j];
            w[j] = tmp;
        }
    }

    // O(n)
    static class MismatchTrackingSolver implements Solver {
        @Override
        public boolean buddyStrings(String s, String goal) {
            int n = s.length();
            if (n != goal.length()) {
                return false;
            }

            // Already equal: need at least one duplicate character to swap.
            if (s.equals(goal)) {
                boolean[] seen = new boolean[26];
                for (int i = 0; i < n; i++) {
                    char c = s.charAt(i);
                    if (seen[c - 'a']) {
                        return true;
                    }
                    seen[c - 'a'] = true;
                }
                return false;
            }

            // Find all mismatched positions; bail out past two.
            int first = -1, second = -1;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == goal.charAt(i)) {
                    continue;
                }
                if (first == -1) {
                    first = i;
                } else if (second == -1) {
                    second = i;
                } else {
                    return false; // three or more mismatches
                }
            }

            return first != -1 && second != -1 && s.charAt(first) == goal.charAt(second)
                    && s.charAt(second) == goal.charAt(first);
        }
    }

}
