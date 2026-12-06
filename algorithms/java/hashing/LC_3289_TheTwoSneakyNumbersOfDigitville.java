package hashing;

import java.util.HashSet;
import java.util.Set;

public class LC_3289_TheTwoSneakyNumbersOfDigitville {
    public int[] getSneakyNumbers(int[] nums) {
        int[] mischievous = new int[2];
        int at = 0;

        Set<Integer> s = new HashSet<>();

        for (int n: nums) {
            if (s.contains(n)) {
                mischievous[at++] = n;
            } else {
                s.add(n);
            }
        }

        return mischievous;
    }
}
