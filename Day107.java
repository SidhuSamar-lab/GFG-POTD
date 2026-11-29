// Minimum Edges Between Two Vertices
// Difficulty: EasyAccuracy: 70.65%Submissions: 6K+Points: 2
// Given an undirected graph represented by an adjacency list adj[][] and two vertices u and v, find the minimum number of edges in a path from vertex u to vertex v.

// If no path exists between the two vertices, return -1.

// Examples:

// Input: adj[][] = [[1], [0, 2], [1, 3], [2, 4, 5], [3, 5], [4, 3]], u = 2, v = 5

// Output: 2
// Explanation: The path between vertex 2 and vertex 5: 2 -> 3 -> 5, has 2 edges.
// Input: adj[][] = [[2, 3], [2], [1, 0], [0], [5], [4]], u = 1, v = 5

// Output: -1
// Explanation: There is no path between the two vertices.
// Constraints:

// 2 ≤ adj.size() ≤ 105
// 0 ≤ adj[i][j], u, v < adj.size()
// u != v



import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new ArrayDeque<>();
        dist[u] = 0;
        q.offer(u);
        while (!q.isEmpty()) {
            int curr = q.poll();
            if (curr == v) {
                return dist[v];
            }
            for (int next : adj.get(curr)) {
                if (dist[next] == -1) {
                    dist[next] = dist[curr] + 1;
                    q.offer(next);
                }
            }
        }
        return -1;
    }
}