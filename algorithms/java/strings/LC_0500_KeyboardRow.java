// https://leetcode.com/problems/keyboard-row/description/
package strings;

import java.util.ArrayList;
import java.util.List;

public class LC_0500_KeyboardRow {
    public String[] findWords(String[] words) {
        String[] rows = new String[] {
            "qwertyuiop",
            "asdfghjkl",
            "zxcvbnm"
        };

        List<String> oneRows = new ArrayList<>();
        for (String w: words) {
            if (isInRow(w, rows[0])
                || isInRow(w, rows[1])
                || isInRow(w, rows[2])) {
                    oneRows.add(w);
                }
        }

        return oneRows.toArray(new String[0]);
    }

    private boolean isInRow(String w, String row) {
        for (char c: w.toCharArray()) {
            if (row.indexOf(Character.toLowerCase(c)) == -1) {
                return false;
            }
        }
        return true;
    }
}
