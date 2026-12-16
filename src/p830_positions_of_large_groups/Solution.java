package p830_positions_of_large_groups;

import java.util.ArrayList;
import java.util.List;

class Solution {

    public List<List<Integer>> largeGroupPositions(String s) {
        int n = s.length();

        List<List<Integer>> result = new ArrayList<>();

        int start = 0;

        while (start < n) {
            int end = start;

            while (end < n && s.charAt(start) == s.charAt(end)) {
                end++;
            }
            if (end - start >= 3) {
                List<Integer> largeGroup = List.of(start, end - 1);
                result.add(largeGroup);
            }
            start = end;
        }

        return result;
    }
}
