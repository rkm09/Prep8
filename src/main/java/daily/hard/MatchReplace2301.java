package daily.hard;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MatchReplace2301 {
    static void main() {
        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = {{'e','3'},{'t','7'},{'t','8'}};
        System.out.println(matchReplacement(s, sub, mappings));
    }

//  hashmap; time: O(n^2), space: O(n)
    public static boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length(), m = sub.length();
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] arr : mappings)
            map.computeIfAbsent(arr[0], k -> new HashSet<>())
                    .add(arr[1]);
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (s.charAt(i + j) != sub.charAt(j) &&
                        (!map.containsKey(sub.charAt(j))
                || (!map.get(sub.charAt(j)).contains(s.charAt(i + j)))))
                    break;
                if (j == m - 1)
                    return true;
            }
        }

        return false;
    }

//    bit manipulation; time: O(mn), space: O(1)  [faster]
    public static boolean matchReplacement1(String s, String sub, char[][] mappings) {
        int n = s.length(), m = sub.length();
        long[] allowed = new long[62];
        for (int i = 0; i < 62; i++)
            allowed[i] = 1L << i;
        for (char[] arr : mappings)
            allowed[id(arr[0])] |= 1L << id(arr[1]);
        for (int i = 0;  i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if ((allowed[id(sub.charAt(j))] & (1L << id(s.charAt(i + j)))) == 0)
                    break;
                if (j == m - 1)
                    return true;
            }
        }

        return false;
    }

    private static int id(char c) {
        if (c >= '0' && c <= '9')
            return c - '0';
        if (c >= 'A' && c <= 'Z')
            return c - 'A' + 10;
        return c - 'a' + 36;
    }
}

/*
You are given two strings s and sub. You are also given a 2D character array mappings where mappings[i] = [oldi, newi]
indicates that you may perform the following operation any number of times:
Replace a character oldi of sub with newi.
Each character in sub cannot be replaced more than once.
Return true if it is possible to make sub a substring of s by replacing zero or more characters according to mappings.
Otherwise, return false.
A substring is a contiguous non-empty sequence of characters within a string.
Example 1:
Input: s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
Output: true
Explanation: Replace the first 'e' in sub with '3' and 't' in sub with '7'.
Now sub = "l3e7" is a substring of s, so we return true.
Example 2:
Input: s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
Output: false
Explanation: The string "f00l" is not a substring of s and no replacements can be made.
Note that we cannot replace '0' with 'o'.
Example 3:
Input: s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
Output: true
Explanation: Replace the first and second 'e' in sub with '3' and 'd' in sub with 'b'.
Now sub = "l33tb" is a substring of s, so we return true.
Constraints:
1 <= sub.length <= s.length <= 5000
0 <= mappings.length <= 1000
mappings[i].length == 2
oldi != newi
s and sub consist of uppercase and lowercase English letters and digits.
oldi and newi are either uppercase or lowercase English letters or digits.
 */

/*
We can replace the hash table of sets from Approach 1 with bitmasks. Because the problem only uses uppercase English
letters, lowercase English letters, and digits, there are 62 possible characters in total. A single 64-bit integer
can therefore store a bitmask of all characters that a given character can match.
We use a helper function id to map each of the 62 characters to a unique index in [0,61], and maintain an array
allowed of 62 bitmasks where bit id(y) of allowed[id(x)] is 1 if and only if character x in sub can match character
y in s. During initialization, we set bit id(x) of allowed[id(x)] to 1 for every character x (since a character can
always match itself), and then for each [oldi,newi] in mappings, we set bit id(newi) of allowed[id(oldi)] to 1.
We then enumerate every candidate substring of s just as in Approach 1, testing whether bit id(s[i+j]) is set
in allowed[id(sub[j])] with a single bitwise AND.
 */