package p821_shortest_distance_to_a_character;

class Solution {

    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] distances = new int[n];

        int lastPosition = -n;

        // Left to right
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) {
                lastPosition = i;
            }

            distances[i] = i - lastPosition;
        }

        int nextPosition = Integer.MAX_VALUE;

        // Right to left
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == c) {
                nextPosition = i;
            }

            distances[i] = Math.min(distances[i], nextPosition - i);
        }

        return distances;
    }
}
