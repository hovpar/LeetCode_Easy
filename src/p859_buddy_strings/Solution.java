package p859_buddy_strings;

class Solution {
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
                return false;
            } // three or more mismatches
        }

        return first != -1 && second != -1 && s.charAt(first) == goal.charAt(second)
                && s.charAt(second) == goal.charAt(first);
    }
}
