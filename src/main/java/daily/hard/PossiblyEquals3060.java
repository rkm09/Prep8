package daily.hard;

public class PossiblyEquals3060 {
    static void main() {
        String s1 = "internationalization";
        String s2 = "i18n";
        System.out.println(possiblyEquals(s1, s2));
    }

    public static boolean possiblyEquals(String s1, String s2) {
        return true;
    }
}

/*
An original string, consisting of lowercase English letters, can be encoded by the following steps:
Arbitrarily split it into a sequence of some number of non-empty substrings.
Arbitrarily choose some elements (possibly none) of the sequence, and replace each with its length (as a numeric string).
Concatenate the sequence as the encoded string.
For example, one way to encode an original string "abcdefghijklmnop" might be:
Split it as a sequence: ["ab", "cdefghijklmn", "o", "p"].
Choose the second and third elements to be replaced by their lengths, respectively. The sequence becomes
["ab", "12", "1", "p"].
Concatenate the elements of the sequence to get the encoded string: "ab121p".
Given two encoded strings s1 and s2, consisting of lowercase English letters and digits 1-9 (inclusive), return
true if there exists an original string that could be encoded as both s1 and s2. Otherwise, return false.
Note: The test cases are generated such that the number of consecutive digits in s1 and s2 does not exceed 3.
Example 1:
Input: s1 = "internationalization", s2 = "i18n"
Output: true
Explanation: It is possible that "internationalization" was the original string.
- "internationalization"
  -> Split:       ["internationalization"]
  -> Do not replace any element
  -> Concatenate:  "internationalization", which is s1.
- "internationalization"
  -> Split:       ["i", "nternationalizatio", "n"]
  -> Replace:     ["i", "18",                 "n"]
  -> Concatenate:  "i18n", which is s2
Example 2:
Input: s1 = "l123e", s2 = "44"
Output: true
Explanation: It is possible that "leetcode" was the original string.
- "leetcode"
  -> Split:      ["l", "e", "et", "cod", "e"]
  -> Replace:    ["l", "1", "2",  "3",   "e"]
  -> Concatenate: "l123e", which is s1.
- "leetcode"
  -> Split:      ["leet", "code"]
  -> Replace:    ["4",    "4"]
  -> Concatenate: "44", which is s2.
Example 3:
Input: s1 = "a5b", s2 = "c5b"
Output: false
Explanation: It is impossible.
- The original string encoded as s1 must start with the letter 'a'.
- The original string encoded as s2 must start with the letter 'c'.

Constraints:
1 <= s1.length, s2.length <= 40
s1 and s2 consist of digits 1-9 (inclusive), and lowercase English letters only.
The number of consecutive digits in s1 and s2 does not exceed 3.
 */


/*
import java.util.HashMap;
import java.util.Map;

public class Solution {

    private String s1;
    private String s2;
    private Map<Long, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        long key = encodeState(i, j, diff);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean result = false;

        // Case 1: Consume numeric token(s) from s1 when s1 is not ahead of s2.
        if (i < n && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int val = 0;
            for (int k = i; k < n && k - i < 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    result = true;
                    break;
                }
            }
        }

        // Case 2: Consume numeric token(s) from s2 when s2 is not ahead of s1.
        if (!result && j < m && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int val = 0;
            for (int k = j; k < m && k - j < 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    result = true;
                    break;
                }
            }
        }

        // Case 3: Exact character match at a synchronized boundary.
        if (!result && diff == 0 && i < n && j < m
                && !Character.isDigit(s1.charAt(i)) && !Character.isDigit(s2.charAt(j))) {
            if (s1.charAt(i) == s2.charAt(j) && dfs(i + 1, j + 1, 0)) {
                result = true;
            }
        }

        // Case 4: s1 has surplus wildcard length; absorb one letter from s2.
        if (!result && diff > 0 && j < m && !Character.isDigit(s2.charAt(j))) {
            if (dfs(i, j + 1, diff - 1)) {
                result = true;
            }
        }

        // Case 5: s2 has surplus wildcard length; absorb one letter from s1.
        if (!result && diff < 0 && i < n && !Character.isDigit(s1.charAt(i))) {
            if (dfs(i + 1, j, diff + 1)) {
                result = true;
            }
        }

        memo.put(key, result);
        return result;
    }

    private long encodeState(int i, int j, int diff) {
        // Offset diff into non-negative range; max magnitude is bounded by ~1000.
        long shiftedDiff = (long) diff + 1024L;
        return (((long) i) << 24) | (((long) j) << 16) | (shiftedDiff & 0xFFFFL);
    }
}
 */

