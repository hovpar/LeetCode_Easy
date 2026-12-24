package p844_backspace_string_compare;

import java.util.Stack;

class SolutionVariants {

    interface Solver {
        boolean backspaceCompare(String s, String t);
    }

    static class StackSolver implements Solver {
        @Override
        public boolean backspaceCompare(String s, String t) {

            return buildWord(s).equals(buildWord(t));
        }

        private String buildWord(String word) {
            Stack<Character> stack = new Stack<>();

            for (char ch : word.toCharArray()) {
                if (ch != '#') {
                    stack.push(ch);
                } else if (!stack.empty()) {
                    stack.pop();
                }
            }

            return String.valueOf(stack);

        }
    }

    static class StringBuilderSolver implements Solver {
        @Override
        public boolean backspaceCompare(String s, String t) {

            return buildWord(s).equals(buildWord(t));
        }

        //traverse the string from back
        private String buildWord(String word) {
            StringBuilder res = new StringBuilder(word.length());
            int skip = 0; // how many chars to skip
            for (int i = word.length() - 1; i >= 0; i--) {
                char ch = word.charAt(i);
                if (ch == '#') {
                    skip++;
                } else if (skip > 0) {
                    skip--;
                } else {
                    res.append(ch); // O(1) amortised
                }
            }
            return res.reverse().toString(); // one O(n) reverse at the end
        }
    }

    static class TwoPointerSolver implements Solver {

        @Override
        public boolean backspaceCompare(String s, String t) {
            int i = s.length() - 1; // pointer for s
            int j = t.length() - 1; // pointer for t

            while (i >= 0 || j >= 0) {
                // advance i to the next surviving char in s
                i = findNextValid(s, i);
                // advance j to the next surviving char in t
                j = findNextValid(t, j);

                // both exhausted -> equal
                if (i < 0 && j < 0) {
                    return true;
                }
                // one exhausted, other not -> not equal
                if (i < 0 || j < 0) {
                    return false;
                }
                // surviving chars differ -> not equal
                if (s.charAt(i) != t.charAt(j)) {
                    return false;
                }

                // both valid & equal -> step back and look for the next pair
                i--;
                j--;
            }
            return true;
        }

        /**
         * Starting at index i, walk left past all characters that are deleted by
         * backspaces. Returns the index of the next surviving character, or -1 if none
         * remain.
         */
        private int findNextValid(String word, int i) {
            int skip = 0;
            while (i >= 0) {
                if (word.charAt(i) == '#') {
                    skip++;
                    i--;
                } else if (skip > 0) {
                    skip--;
                    i--;
                } else {
                    break; // i points at a surviving character
                }
            }
            return i;
        }
    }

}
