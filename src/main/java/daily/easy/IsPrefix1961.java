package daily.easy;

public class IsPrefix1961 {
    static void main() {
        String[] words = {"i","love","leetcode","apples"};
        String s = "iloveleetcode";
        System.out.println(isPrefixString(s, words));
    }

//    char by char simulation; time: O(min(m,n)), space: O(1)
    public static boolean isPrefixString(String s, String[] words) {
        int i = 0, n = s.length();
        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                if (i < n && word.charAt(j) == s.charAt(i))
                    i++;
                else
                    return false;
            }
            if (i == n) return true;
        }

        return false;
    }

    public static boolean isPrefixString1(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(word);
            if (s.contentEquals(sb.toString()))
                return true;
        }

        return false;
    }
}

/*
Given a string s and an array of strings words, determine whether s is a prefix string of words.
A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some
positive k no larger than words.length.
Return true if s is a prefix string of words, or false otherwise.
Example 1:
Input: s = "iloveleetcode", words = ["i","love","leetcode","apples"]
Output: true
Explanation:
s can be made by concatenating "i", "love", and "leetcode" together.
Example 2:
Input: s = "iloveleetcode", words = ["apples","i","love","leetcode"]
Output: false
Explanation:
It is impossible to make s using a prefix of arr.

Constraints:
1 <= words.length <= 100
1 <= words[i].length <= 20
1 <= s.length <= 1000
words[i] and s consist of only lowercase English letters.
 */


/*
Let n be the length of s, and let m be the total length of all strings in words.
Time complexity: O(min(n,m)).
Since every string in words is non-empty, we inspect at most n characters (stopping as soon as s is matched or a
mismatch occurs) and at most m characters in total across words, doing O(1) work per character.
 */