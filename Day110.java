// Directed Graph Cycle
// Difficulty: MediumAccuracy: 27.88%Submissions: 632K+Points: 4
// Given a directed graph with V vertices, numbered from 0 to V - 1, represented by an adjacency list adj[][], where adj[u] contains all vertices reachable from vertex u through a directed edge, check whether the graph contains a cycle.

// Return true if cycle exists, otherwise; return false.

// Note: The graph may have multiple connected components. Self-loops are allowed, but repeated edges are not allowed.

// Examples:

// Input: adj[][] = [[1], [2], [0, 3], []]



// Output: true
// Explanation: The diagram clearly shows a cycle 0 -> 1 -> 2 -> 0.
// Input: adj[][] = [[1, 2], [2], [3], []]


// Output: false
// Explanation: The graph does not contain any cycle.
// Constraints:

// 1 ≤ adj.size() ≤ 105
// 0 ≤ adj[i][j] < adj.size()



import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        int[] inDegree = new int[v];
        for (int i = 0; i < v; i++) {
            for (int next : adj.get(i)) {
                inDegree[next]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < v; i++) {
            if (inDegree[i] == 0) {
                q.offer(i);
            }
        }

        int count = 0;
        while (!q.isEmpty()) {
            int curr = q.poll();
            count++;
            for (int next : adj.get(curr)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return count != v;
    }
}