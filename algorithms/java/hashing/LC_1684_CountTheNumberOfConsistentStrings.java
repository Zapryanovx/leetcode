package hashing;

import java.util.Set;
import java.util.stream.Collectors;

public class LC_1684_CountTheNumberOfConsistentStrings {
    public int countConsistentStrings(String allowed, String[] words) {
        Set<Character> charSet = allowed.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.toSet());

        int cnt = 0;

        for (String w: words) {
            boolean isAllowed = true;

            for (char ch: w.toCharArray()) {
                if (!charSet.contains(ch)) {
                    isAllowed = false;
                    break;
                }
            }

            if (isAllowed) {
                cnt++;
            }
        }

        return cnt;
    }
}
