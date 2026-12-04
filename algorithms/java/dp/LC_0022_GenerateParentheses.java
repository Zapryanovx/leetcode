// https://leetcode.com/problems/generate-parentheses/description/
package dp;

import java.util.ArrayList;
import java.util.List;

public class LC_0022_GenerateParentheses {
    public List<String> generateParenthesis(int n) {
        List<List<String>> dp = new ArrayList<>();
        dp.add(new ArrayList<>());
        dp.get(0).add("");

        for (int k = 1; k <= n; k++) {
            List<String> current = new ArrayList<>();

            for (int i = 0; i < k; i++) {
                for (String inside : dp.get(i)) {
                    for (String after : dp.get(k - 1 - i)) {
                        current.add("(" + inside + ")" + after);
                    }
                }
            }

            dp.add(current);
        }

        return dp.get(n);
    }
}
