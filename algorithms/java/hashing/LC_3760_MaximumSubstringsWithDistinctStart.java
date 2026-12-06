package hashing;

import java.util.HashSet;
import java.util.Set;

public class LC_3760_MaximumSubstringsWithDistinctStart {
    public int maxDistinct(String s) {
        Set<Character> set = new HashSet<>();

        for (char ch: s.toCharArray()) {
            set.add(ch);
        }

        return set.size();
    }
}
