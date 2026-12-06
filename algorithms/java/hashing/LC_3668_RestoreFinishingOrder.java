// https://leetcode.com/problems/restore-finishing-order/
package hashing;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class LC_3668_RestoreFinishingOrder {
    public int[] recoverOrder(int[] order, int[] friends) {
        Set<Integer> s = Arrays.stream(friends)
                                .boxed()
                                .collect(Collectors.toSet());

        int[] ordered = new int[friends.length];
        int at = 0;

        for (int o: order) {
            if (s.contains(o)) {
                ordered[at++] = o;
            }
        }

        return ordered;
    }
}
