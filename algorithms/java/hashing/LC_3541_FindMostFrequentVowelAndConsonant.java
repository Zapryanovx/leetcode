package hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class LC_3541_FindMostFrequentVowelAndConsonant {
    public int maxFreqSum(String s) {
        Set<Character> set = Set.of('a', 'e', 'i', 'o', 'u');
        Map<Character, Integer> m = new HashMap<>();

        int vowel = 0;
        int consonant = 0;

        for (char ch: s.toCharArray()) {
            m.put(ch, m.getOrDefault(ch, 0) + 1);
            if (set.contains(ch)) {
                vowel = Math.max(vowel, m.get(ch));
            } else {
                consonant = Math.max(consonant, m.get(ch));
            }

        }

        return vowel + consonant;
    }
}
