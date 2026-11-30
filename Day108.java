// Count Paths Between Two Vertices
// Difficulty: MediumAccuracy: 56.57%Submissions: 39K+Points: 4
// Given a Directed Acyclic Graph (DAG) with V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][], where adj[i] contains all vertices reachable from vertex i through a directed edge.

// You are also given two vertices u and v, count the total number of distinct paths from vertex u to vertex v. If no path exists between vertex u and vertex v, return 0.

// Note: Since the number of distinct paths can be very large, return modulo 109 + 7.

// Examples:

// Input: adj[][] = [[1, 2, 4], [3, 4], [4], [2], []], u = 0, v = 4
// Output: 4
// Explanation: 

// There are 4 paths from 0 to 4.
// 0 -> 4
// 0 -> 1 -> 4
// 0 -> 2 -> 4
// 0 -> 1 -> 3 -> 2 -> 4.
// Input: adj[][] = [[1, 3], [2, 3], [3], []], u = 0, v = 3
// Output: 3
// Explanation:

// There are 3 paths from 0 to 3.
// 0 -> 3
// 0 -> 1 -> 3
// 0 -> 1 -> 2 -> 3.
// Constraints:

// 2 ≤ adj.size() ≤ 5 * 104
// 0 ≤ adj[i][j], u, v < adj.size()
// u != v




import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int mod = 1000000007;
        int[] inDegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int next : adj.get(i)) {
                inDegree[next]++;
            }
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                q.offer(i);
            }
        }
        long[] ways = new long[n];
        ways[u] = 1;
        while (!q.isEmpty()) {
            int curr = q.poll();
            for (int next : adj.get(curr)) {
                ways[next] = (ways[next] + ways[curr]) % mod;
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    q.offer(next);
                }
            }
        }
        return (int) ways[v];
    }
}