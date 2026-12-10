package daily.medium;

public class ResultingString3561 {
    static void main() {
        String s = "adcb";
        System.out.println(resultingString(s));
    }

//    string builder as stack; time: O(n), space: O(n)
    public static String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (!sb.isEmpty()) {
                int diff = Math.abs(sb.charAt(sb.length() - 1) - c);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(c);
        }

        return sb.toString();
    }

//    slight improvement on TLE
    public static String resultingStringX1(String s) {
        if (s.length() < 2) return s;
        StringBuilder sb = new StringBuilder(s);
        int i = 1;
        while (i < sb.length()) {
            int curr = sb.charAt(i);
            int prev = sb.charAt(i - 1);
            int diff = Math.abs(curr - prev);
            if (diff == 1 || diff == 25) {
//                still not ideal, but works!
                sb.delete(i - 1, i + 1);
                if (i > 1) {
                    i--;
                }
            } else {
                i++;
            }
        }
        return sb.toString();
    }

//    TLE;
    public static String resultingStringX(String s) {
        if (s.length() < 2) return s;
        StringBuilder sb = new StringBuilder(s);
        for (int i = 1; i < sb.length(); i++) {
            int curr = sb.charAt(i);
            int prev = sb.charAt(i - 1);
            if ( ((char) (prev + 1) == curr) || ((char) (prev - 1) == curr) ||
                    ((char) (prev) == 'a' && (char) curr == 'z') ||
                    ((char) (prev) == 'z' && (char) curr == 'a')) {
                sb.delete(i - 1, i + 1);
//                reset leads to TLE!
                i = 0;
            }
        }

        return sb.toString();
    }
}

/*
You are given a string s consisting of lowercase English letters.
You must repeatedly perform the following operation while the string s has at least two consecutive characters:
Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order
(e.g., 'a' and 'b', or 'b' and 'a').
Shift the remaining characters to the left to fill the gap.
Return the resulting string after no more operations can be performed.
Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.
Example 1:
Input: s = "abc"
Output: "c"
Explanation:
Remove "ab" from the string, leaving "c" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "c".
Example 2:
Input: s = "adcb"
Output: ""
Explanation:
Remove "dc" from the string, leaving "ab" as the remaining string.
Remove "ab" from the string, leaving "" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "".
Example 3:
Input: s = "zadb"
Output: "db"
Explanation:
Remove "za" from the string, leaving "db" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "db".

Constraints:
1 <= s.length <= 10^5
s consists only of lowercase English letters.
 */

/*
TLE case:
Why It Times Out:
Quadratic Resets (O(n^2) Loop Iterations):
Every time you delete a pair at (i - 1, i), setting i = 0 restarts the scan from the very beginning of sb
(and then for's i++ makes i = 1). If there are roughly 50,000 removals across a string of length 100,000,
scanning back from index 0 repeatedly does roughly n/2 * n/2 = ~ 2.5 * 10^9 loop steps in the worst case.
Costly StringBuilder.delete(start, end) Shifts:
In Java's StringBuilder, deleting characters from the middle shifts all subsequent characters left via
System.arraycopy. Doing this repeatedly on a string up to 10^5 characters adds extra linear shifting overhead
on top of the restarted scans.
Why Resetting to 0 Is Unnecessary:
Deleting sb[i - 1] and sb[i] only brings two new neighbors into contact: the character before the deleted pair
and the character after the deleted pair. Everything to the left of i - 1 has already been checked and cannot
suddenly form a new consecutive pair just because two characters to its right disappeared.
 */
