// https://leetcode.com/problems/reverse-degree-of-a-string/description/
package strings;

public class LC_3498_ReverseDegreeOfAString {
    public int reverseDegree(String s) {
        int total = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            total += (26 - (s.charAt(i) - 'a')) * (i + 1);
        }
        return total;
    }
}
