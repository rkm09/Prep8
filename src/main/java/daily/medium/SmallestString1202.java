package daily.medium;

import java.util.*;

public class SmallestString1202 {
    static void main() {
        List<Integer> li = List.of(0,3);
        List<Integer> li1 = List.of(1,2);
        List<List<Integer>> pairs = new ArrayList<>();
        pairs.add(li); pairs.add(li1);
        System.out.println(smallestStringWithSwaps("dcab", pairs));
    }

//    union find; time: O(NlogN), space: O(N)
    public static String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        UnionFind uf = new UnionFind(n);
        for (List<Integer> pair :  pairs)
            uf.union(pair.get(0), pair.get(1));
        Map<Integer, PriorityQueue<Character>> charGroups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            charGroups.computeIfAbsent(root, k -> new PriorityQueue<>())
                    .offer(s.charAt(i));
        }
        char[] res = new char[n];
        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            res[i] = charGroups.get(root).poll();
        }

        return new String(res);
    }

    static class UnionFind {
        private final int[] parent;
        private final int[] rank;
        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++)
                parent[i] = i;
        }

        int find(int i) {
            if (parent[i] != i)
                parent[i] = find(parent[i]);
            return parent[i];
        }

        void union(int x, int y) {
            int px = find(parent[x]);
            int py = find(parent[y]);
            if (px != py) {
                if (rank[px] > rank[py])
                    parent[py] = px;
                else if (rank[py] > rank[px])
                    parent[px] = py;
                else {
                    parent[py] = px;
                    rank[px]++;
                }
            }
        }
    }
}

/*
You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates 
2 indices(0-indexed) of the string.
You can swap the characters at any pair of indices in the given pairs any number of times.
Return the lexicographically smallest string that s can be changed to after using the swaps.
Example 1:
Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explanation:
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"
Example 2:
Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
Output: "abcd"
Explanation:
Swap s[0] and s[3], s = "bcad"
Swap s[0] and s[2], s = "acbd"
Swap s[1] and s[2], s = "abcd"
Example 3:
Input: s = "cba", pairs = [[0,1],[1,2]]
Output: "abc"
Explanation:
Swap s[0] and s[1], s = "bca"
Swap s[1] and s[2], s = "bac"
Swap s[0] and s[1], s = "abc"

Constraints:
1 <= s.length <= 10^5
0 <= pairs.length <= 10^5
0 <= pairs[i][0], pairs[i][1] < s.length
s only contains lower case English letters.
 */

/*
Let n be the length of s and m be the number of pairs
Time Complexity:
O((n + m).alpha(n) + NlogN), which simplifies to O(n log n) for n, m < 10^5, where alpha(n) is the inverse Ackermann
function. Each of the n characters is pushed into and popped from a min-heap once ($\sum k_c \log k_c <= n log n).
 */

/*
To get the lexicographically smallest string, treat index swaps as connected components in a graph:
If index a can swap with b and b can swap with c, then {a, b, c} form one connected component.
Any character inside a connected component can reach any index inside that same component through a sequence of swaps.
Therefore, within each connected component, place the smallest character at the smallest index, the next smallest at
the next index, and so on.
Because iterating i from 0 to n - 1 naturally visits the indices of every connected component in ascending order,
we can:
Group indices into connected components using Disjoint Set Union (Union-Find) with path compression and union by size.
Store each component's characters in a min-heap (PriorityQueue<Character>) keyed by component root.
Iterate i from 0 to n - 1, look up i's component root, and poll the smallest remaining character for result[i].
 */