package hashing;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LC_2913_SubarraysDistinctElementSumOfSquaresI {
    public int sumCounts(List<Integer> nums) {
        int res = 0;

        for (int i = 0; i < nums.size(); i++) {
            Set<Integer> s = new HashSet<>();
            for (int j = i; j < nums.size(); j++) {
                s.add(nums.get(j));
                res += s.size() * s.size();
            }
        }

        return res;
    }
}
