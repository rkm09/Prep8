package daily.hard;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class AppealSum2262 {
    static void main() {
        String s = "abbca";
        System.out.println(appealSum(s));
    }

//    contribution method; time: O(n), space: O(1)
    public static long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long sum = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            sum += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }

        return sum;
    }

//     TLE; time: O(n^2), space: O(n)
    public static long appealSumX(String s) {
        int n = s.length();
        long res = 0;
        Set<Character> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                set.add(s.charAt(j));
                res += set.size();
            }
            set.clear();
        }

        return res;
    }
}

/*
The appeal of a string is the number of distinct characters found in the string.
For example, the appeal of "abbca" is 3 because it has 3 distinct characters: 'a', 'b', and 'c'.
Given a string s, return the total appeal of all of its substrings.
A substring is a contiguous sequence of characters within a string.
Example 1:
Input: s = "abbca"
Output: 28
Explanation: The following are the substrings of "abbca":
- Substrings of length 1: "a", "b", "b", "c", "a" have an appeal of 1, 1, 1, 1, and 1 respectively. The sum is 5.
- Substrings of length 2: "ab", "bb", "bc", "ca" have an appeal of 2, 1, 2, and 2 respectively. The sum is 7.
- Substrings of length 3: "abb", "bbc", "bca" have an appeal of 2, 2, and 3 respectively. The sum is 7.
- Substrings of length 4: "abbc", "bbca" have an appeal of 3 and 3 respectively. The sum is 6.
- Substrings of length 5: "abbca" has an appeal of 3. The sum is 3.
The total sum is 5 + 7 + 7 + 6 + 3 = 28.
Example 2:
Input: s = "code"
Output: 20
Explanation: The following are the substrings of "code":
- Substrings of length 1: "c", "o", "d", "e" have an appeal of 1, 1, 1, and 1 respectively. The sum is 4.
- Substrings of length 2: "co", "od", "de" have an appeal of 2, 2, and 2 respectively. The sum is 6.
- Substrings of length 3: "cod", "ode" have an appeal of 3 and 3 respectively. The sum is 6.
- Substrings of length 4: "code" has an appeal of 4. The sum is 4.
The total sum is 4 + 6 + 6 + 4 = 20.

Constraints:
1 <= s.length <= 10^5
s consists of lowercase English letters.
 */

/*
The appeal of a string is the number of distinct characters in it. The most direct approach enumerates every
substring and counts its distinct characters, taking O(n^2) time. This is too slow when n can be up to 10^5, so we
need to optimize it.
Instead of enumerating substrings, we can count the contribution of each position. The sum of all character
contributions is the answer. For the character s(i)
at position i, we count how many substrings receive a contribution of 1 from it. To avoid counting the same character
more than once in a substring, we attribute each distinct character's contribution to its first occurrence in that
substring. Thus, s(i) contributes to a substring if and only if:
The substring contains position i.
The character s(i) does not appear in the substring before position i.
 */