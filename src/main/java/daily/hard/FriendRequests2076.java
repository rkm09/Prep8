package daily.hard;

import java.util.Arrays;

public class FriendRequests2076 {
    static void main() {
        int[][] restrictions = {{0,1},{1,2},{2,3}};
        int[][] requests = {{0,4},{1,2},{3,1},{3,4}};
        System.out.println(Arrays.toString(friendRequests(5, restrictions, requests)));
    }

//    union find; time: (n + q.m.alpha(n)), space: O(n)
    public static boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int len = requests.length;
        boolean[] res = new boolean[len];
        UnionFind dsu = new UnionFind(n);
        for (int i = 0; i < len; i++) {
            int[] req = requests[i];
            int px = dsu.find(req[0]);
            int py = dsu.find(req[1]);
            if (px != py) {
                boolean check = true;
                for (int[] restrict : restrictions) {
                    int pu = dsu.find(restrict[0]);
                    int pv = dsu.find(restrict[1]);
                    if ((px == pu && py == pv) || (px == pv && py == pu)) {
                        check = false;
                        break;
                    }
                }
                if (check) {
                    dsu.union(px, py);
                    res[i] = true;
                }
            } else
                res[i] = true;
        }

        return res;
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
//        path compression
        int find(int i) {
            if (parent[i] != i)
                parent[i] = find(parent[i]);
            return parent[i];
        }

        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                if (rank[rootX] > rank[rootY])
                    parent[rootY] = rootX;
                else if (rank[rootX] < rank[rootY])
                    parent[rootX] = rootY;
                else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }
}

/*
You are given an integer n indicating the number of people in a network. Each person is labeled from 0 to n - 1.
You are also given a 0-indexed 2D integer array restrictions, where restrictions[i] = [xi, yi] means that person xi
and person yi cannot become friends, either directly or indirectly through other people.
Initially, no one is friends with each other. You are given a list of friend requests as a 0-indexed 2D integer array
requests, where requests[j] = [uj, vj] is a friend request between person uj and person vj.
A friend request is successful if uj and vj can be friends. Each friend request is processed in the given order
(i.e., requests[j] occurs before requests[j + 1]), and upon a successful request, uj and vj become direct friends for
all future friend requests.
Return a boolean array result, where each result[j] is true if the jth friend request is successful or false if it
is not.
Note: If uj and vj are already direct friends, the request is still successful.
Example 1:
Input: n = 3, restrictions = [[0,1]], requests = [[0,2],[2,1]]
Output: [true,false]
Explanation:
Request 0: Person 0 and person 2 can be friends, so they become direct friends.
Request 1: Person 2 and person 1 cannot be friends since person 0 and person 1 would be indirect friends (1--2--0).
Example 2:
Input: n = 3, restrictions = [[0,1]], requests = [[1,2],[0,2]]
Output: [true,false]
Explanation:
Request 0: Person 1 and person 2 can be friends, so they become direct friends.
Request 1: Person 0 and person 2 cannot be friends since person 0 and person 1 would be indirect friends (0--2--1).
Example 3:
Input: n = 5, restrictions = [[0,1],[1,2],[2,3]], requests = [[0,4],[1,2],[3,1],[3,4]]
Output: [true,false,true,false]
Explanation:
Request 0: Person 0 and person 4 can be friends, so they become direct friends.
Request 1: Person 1 and person 2 cannot be friends since they are directly restricted.
Request 2: Person 3 and person 1 can be friends, so they become direct friends.
Request 3: Person 3 and person 4 cannot be friends since person 0 and person 1 would be indirect friends (0--4--3--1).

Constraints:
2 <= n <= 1000
0 <= restrictions.length <= 1000
restrictions[i].length == 2
0 <= xi, yi <= n - 1
xi != yi
1 <= requests.length <= 1000
requests[j].length == 2
0 <= uj, vj <= n - 1
uj != vj
 */

/*
Time Complexity: (n + q.m.alpha(n))
Let n be the number of people, m be the length of restrictions, q be the length of requests, and α(alpha) be the
inverse Ackermann function, which represents the amortized time complexity of a union-find operation with path
compression and union by rank.
Initializing the union-find structure takes O(n) time. For each of the q requests, in the worst case we iterate
through all m restrictions and perform find operations, which take O(α(n)) time each.
 */