// https://leetcode.com/problems/longest-palindrome/
package hashing;

import java.util.HashMap;
import java.util.Map;

public class LC_0409_LongestPalindrome {
    public int longestPalindrome(String s) {
        Map<Character, Integer> m = new HashMap<>();

        for (char ch: s.toCharArray()) {
            m.put(ch, m.getOrDefault(ch, 0) + 1);
        }

        int l = 0;
        boolean centre = false;
        for (var c: m.values()) {
            l += c / 2;
            if (!centre && c % 2 != 0) {
                centre = true;
            }
        }

        return centre ? l * 2 + 1 : l * 2;
    }
}
