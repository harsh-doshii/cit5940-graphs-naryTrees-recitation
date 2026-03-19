import java.util.*;

public class AdjacencyMatrixBoilerplate {

    /**
     * Build an adjacency matrix representation of an undirected graph.
     *
     * @param n     number of nodes (labeled 0 to n-1)
     * @param edges array of edges, each edge is {u, v}
     * @return n x n matrix where matrix[i][j] = 1 if there's an edge between i and j
     */
    public static int[][] buildAdjacencyMatrix(int n, int[][] edges) {


        return null; // replace this
    }

    // ==================== TEST HARNESS (DO NOT MODIFY) ====================

    public static void main(String[] args) {
        int passed = 0;
        int total = 0;

        // --- Test 1: Triangle graph ---
        // 0 -- 1
        //  \  /
        //   2
        {
            total++;
            int n = 3;
            int[][] edges = {{0, 1}, {0, 2}, {1, 2}};
            int[][] result = buildAdjacencyMatrix(n, edges);
            int[][] expected = {
                {0, 1, 1},
                {1, 0, 1},
                {1, 1, 0}
            };
            boolean ok = matrixEquals(result, expected);
            System.out.println("Test 1 (triangle):         " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 2: Linear chain 0-1-2-3 ---
        {
            total++;
            int n = 4;
            int[][] edges = {{0, 1}, {1, 2}, {2, 3}};
            int[][] result = buildAdjacencyMatrix(n, edges);
            int[][] expected = {
                {0, 1, 0, 0},
                {1, 0, 1, 0},
                {0, 1, 0, 1},
                {0, 0, 1, 0}
            };
            boolean ok = matrixEquals(result, expected);
            System.out.println("Test 2 (linear chain):     " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 3: No edges ---
        {
            total++;
            int n = 3;
            int[][] edges = {};
            int[][] result = buildAdjacencyMatrix(n, edges);
            int[][] expected = {
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
            };
            boolean ok = matrixEquals(result, expected);
            System.out.println("Test 3 (no edges):         " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 4: Complete graph K4 ---
        {
            total++;
            int n = 4;
            int[][] edges = {{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}};
            int[][] result = buildAdjacencyMatrix(n, edges);
            int[][] expected = {
                {0, 1, 1, 1},
                {1, 0, 1, 1},
                {1, 1, 0, 1},
                {1, 1, 1, 0}
            };
            boolean ok = matrixEquals(result, expected);
            System.out.println("Test 4 (complete K4):      " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        System.out.println("\nResult: " + passed + "/" + total + " passed");
    }

    private static boolean matrixEquals(int[][] a, int[][] b) {
        if (a == null || b == null) return false;
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (a[i].length != b[i].length) return false;
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] != b[i][j]) return false;
            }
        }
        return true;
    }
}
