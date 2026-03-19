import java.util.*;

public class AdjacencyListBoilerplate {

    /**
     * Build an adjacency list representation of an undirected graph.
     *
     * @param n     number of nodes (labeled 0 to n-1)
     * @param edges array of edges, each edge is {u, v}
     * @return adjacency list as a Map from node → list of neighbors
     */
    public static Map<Integer, List<Integer>> buildAdjacencyList(int n, int[][] edges) {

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
            Map<Integer, List<Integer>> result = buildAdjacencyList(n, edges);

            boolean ok = result != null
                && result.size() == 3
                && sortedEquals(result.get(0), Arrays.asList(1, 2))
                && sortedEquals(result.get(1), Arrays.asList(0, 2))
                && sortedEquals(result.get(2), Arrays.asList(0, 1));

            System.out.println("Test 1 (triangle):         " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 2: Linear chain 0-1-2-3-4 ---
        {
            total++;
            int n = 5;
            int[][] edges = {{0, 1}, {1, 2}, {2, 3}, {3, 4}};
            Map<Integer, List<Integer>> result = buildAdjacencyList(n, edges);

            boolean ok = result != null
                && result.size() == 5
                && sortedEquals(result.get(0), Arrays.asList(1))
                && sortedEquals(result.get(1), Arrays.asList(0, 2))
                && sortedEquals(result.get(2), Arrays.asList(1, 3))
                && sortedEquals(result.get(3), Arrays.asList(2, 4))
                && sortedEquals(result.get(4), Arrays.asList(3));

            System.out.println("Test 2 (linear chain):     " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 3: Disconnected nodes ---
        {
            total++;
            int n = 4;
            int[][] edges = {{0, 1}};
            Map<Integer, List<Integer>> result = buildAdjacencyList(n, edges);

            boolean ok = result != null
                && result.size() == 4
                && sortedEquals(result.get(0), Arrays.asList(1))
                && sortedEquals(result.get(1), Arrays.asList(0))
                && sortedEquals(result.get(2), Arrays.asList())
                && sortedEquals(result.get(3), Arrays.asList());

            System.out.println("Test 3 (disconnected):     " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 4: Star graph (0 connected to all) ---
        {
            total++;
            int n = 5;
            int[][] edges = {{0, 1}, {0, 2}, {0, 3}, {0, 4}};
            Map<Integer, List<Integer>> result = buildAdjacencyList(n, edges);

            boolean ok = result != null
                && result.size() == 5
                && sortedEquals(result.get(0), Arrays.asList(1, 2, 3, 4))
                && sortedEquals(result.get(1), Arrays.asList(0))
                && sortedEquals(result.get(2), Arrays.asList(0))
                && sortedEquals(result.get(3), Arrays.asList(0))
                && sortedEquals(result.get(4), Arrays.asList(0));

            System.out.println("Test 4 (star graph):       " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        System.out.println("\nResult: " + passed + "/" + total + " passed");
    }

    private static boolean sortedEquals(List<Integer> a, List<Integer> b) {
        if (a == null || b == null) return false;
        List<Integer> sortedA = new ArrayList<>(a);
        List<Integer> sortedB = new ArrayList<>(b);
        Collections.sort(sortedA);
        Collections.sort(sortedB);
        return sortedA.equals(sortedB);
    }
}
