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
            StringBuilder res = new StringBuilder();

            int hashCount = 0;

            for (int i = word.length() - 1; i >= 0; i--) {

                if (word.charAt(i) == '#') {
                    hashCount++;
                    continue;
                }

                if (hashCount > 0) {
                    hashCount--;
                } else {
                    res.insert(0, word.charAt(i));
                }
            }
            return res.toString();
        }
    }

}
