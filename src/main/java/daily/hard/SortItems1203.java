package daily.hard;

import java.util.List;

public class SortItems1203 {
    static void main() {

    }

//    topological sort;
    public static int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        return new int[]{};
    }
}

/*
There are n items each belonging to zero or one of m groups where group[i] is the group that the i-th item belongs to,
and it's equal to -1 if the i-th item belongs to no group. The items and the groups are zero indexed. A group can have
no item belonging to it.
Return a sorted list of the items such that:
The items that belong to the same group are next to each other in the sorted list.
There are some relations between these items where beforeItems[i] is a list containing all the items that should come
before the i-th item in the sorted array (to the left of the i-th item).
Return any solution if there is more than one solution and return an empty list if there is no solution.
Example 1:
Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]
Output: [6,3,4,1,5,2,0,7]
Example 2:
Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3],[],[4],[]]
Output: []
Explanation: This is the same as example 1 except that 4 needs to be before 6 in the sorted list.

Constraints:
1 <= m <= n <= 3 * 10^4
group.length == beforeItems.length == n
-1 <= group[i] <= m - 1
0 <= beforeItems[i].length <= n - 1
0 <= beforeItems[i][j] <= n - 1
i != beforeItems[i][j]
beforeItems[i] does not contain duplicates elements.
 */

/*

To solve this cleanly in O(n + m + E) time where E is the total number of prerequisite edges, model the problem
with two levels of topological sort (Kahn's algorithm):

Assign solo items their own unique group IDs:
Items with group[i] == -1 must still stay together as singletons and be ordered relative to other items/groups.
Assigning each ungrouped item a new ID m, m + 1, ... lets every item belong to a distinct group.

Sort groups first (groupOrder):
If item prev must come before item current, and they belong to different groups (gPrev != gCurr), add a directed
edge gPrev -> gCurr in the group graph.

Topologically sorting the m + soloCount groups gives the exact order in which groups must appear.

Sort items inside each group (itemOrder):
For every prerequisite edge prev -> current, add a directed edge in the item graph.
Topologically sorting all n items produces a valid global item sequence.

Assemble by group order:
Iterate through groupOrder. For each group ID, append all items belonging to that group in the relative order they
appear in itemOrder.
If either topological sort cannot visit all its nodes (a cycle exists at the item level or
across groups), return an empty array.

import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        int totalGroups = nextGroupId;
        List<List<Integer>> groupGraph = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] groupIndegree = new int[totalGroups];

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupIndegree[currGroup]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, totalGroups);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>(totalGroups);
        for (int item : itemOrder) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> itemsInGroup = itemsByGroup.get(g);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int nodeCount) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < nodeCount; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(nodeCount);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : graph.get(u)) {
                if (--indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return order.size() == nodeCount ? order : Collections.emptyList();
    }
}

Complexity Analysis
Time Complexity:
O(n + m + E), where E is the total number of entries across beforeItems.
Both topological sorts visit each vertex and directed edge once.
Space Complexity: O(n + m + E) to store the group graph, item graph, indegree
arrays, queues, and grouped item buckets.
 */