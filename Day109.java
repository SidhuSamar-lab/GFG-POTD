// M-Coloring Problem
// Difficulty: MediumAccuracy: 34.42%Submissions: 209K+Points: 4Average Time: 45m
// Given an undirected graph consisting of V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][], and an integer m, check whether the graph can be colored using at most m different colors such that no two adjacent vertices have the same color.

// Note: The graph may be connected or disconnected.

// Examples:

// Input: adj[][] = [[1, 3, 2], [0, 3], [3, 0], [1, 2, 0]], m = 3
// Output: true
// Explanation: It is possible to color the given graph using 3 colors, for example, one of the possible ways vertices can be colored as follows:

// Vertex 0: Color 1
// Vertex 1: Color 2
// Vertex 2: Color 2
// Vertex 3: Color 3
// Input: adj[][] = [[1, 2], [0, 2], [0, 1]], m = 2
// Output: false
// Explanation: It is not possible to color the given graph using only 2 colors because vertices 0, 1, and 2 form a triangle.
// Constraints:

// adj.size() ≤ 10
// 0 ≤ adj[i][j] < adj.size()
// 1 ≤ m ≤ adj.size()



import java.util.ArrayList;

class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int n = adj.size();
        int[] colors = new int[n];
        return solve(0, n, m, adj, colors);
    }

    private boolean solve(int node, int n, int m, ArrayList<ArrayList<Integer>> adj, int[] colors) {
        if (node == n) {
            return true;
        }
        for (int c = 1; c <= m; c++) {
            if (isSafe(node, c, adj, colors)) {
                colors[node] = c;
                if (solve(node + 1, n, m, adj, colors)) {
                    return true;
                }
                colors[node] = 0;
            }
        }
        return false;
    }

    private boolean isSafe(int node, int col, ArrayList<ArrayList<Integer>> adj, int[] colors) {
        for (int neighbor : adj.get(node)) {
            if (colors[neighbor] == col) {
                return false;
            }
        }
        return true;
    }
}