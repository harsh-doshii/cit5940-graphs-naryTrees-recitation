import java.util.*;

public class NaryLevelOrderBoilerplate {

    // ==================== NODE CLASS (DO NOT MODIFY) ====================
    static class Node {
        int val;
        List<Node> children;

        Node(int val) {
            this.val = val;
            this.children = new ArrayList<>();
        }

        Node(int val, List<Node> children) {
            this.val = val;
            this.children = children;
        }
    }

    /**
     * Given the root of an n-ary tree, return the level order traversal
     * of its nodes' values. (i.e., from left to right, level by level).
     *
     * Example tree:
     *         1
     *       / | \
     *      2  3  4
     *     /|     |
     *    5 6     7
     *
     * Output: [[1], [2, 3, 4], [5, 6, 7]]
     *
     * @param root the root of the n-ary tree (may be null)
     * @return list of lists, where each inner list contains values at that level
     */
    public static List<List<Integer>> levelOrder(Node root) {
        // TODO: Your code here
        // Hint: This is BFS! Use a Queue.

        return null; // replace this
    }

    // ==================== TEST HARNESS (DO NOT MODIFY) ====================

    public static void main(String[] args) {
        int passed = 0;
        int total = 0;

        // --- Test 1: Standard tree ---
        //         1
        //       / | \
        //      2  3  4
        //     /|     |
        //    5 6     7
        {
            total++;
            Node n5 = new Node(5);
            Node n6 = new Node(6);
            Node n7 = new Node(7);
            Node n2 = new Node(2, Arrays.asList(n5, n6));
            Node n3 = new Node(3);
            Node n4 = new Node(4, Arrays.asList(n7));
            Node root = new Node(1, Arrays.asList(n2, n3, n4));

            List<List<Integer>> result = levelOrder(root);
            List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(1),
                Arrays.asList(2, 3, 4),
                Arrays.asList(5, 6, 7)
            );

            boolean ok = result != null && result.equals(expected);
            System.out.println("Test 1 (standard tree):    " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 2: Single node ---
        {
            total++;
            Node root = new Node(42);
            List<List<Integer>> result = levelOrder(root);
            List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(42)
            );

            boolean ok = result != null && result.equals(expected);
            System.out.println("Test 2 (single node):      " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 3: Null root ---
        {
            total++;
            List<List<Integer>> result = levelOrder(null);
            boolean ok = result != null && result.isEmpty();
            System.out.println("Test 3 (null root):        " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 4: Wide tree (one level with many children) ---
        //       1
        //  / | | | \
        // 2 3 4 5  6
        {
            total++;
            Node root = new Node(1, Arrays.asList(
                new Node(2), new Node(3), new Node(4), new Node(5), new Node(6)
            ));
            List<List<Integer>> result = levelOrder(root);
            List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(1),
                Arrays.asList(2, 3, 4, 5, 6)
            );

            boolean ok = result != null && result.equals(expected);
            System.out.println("Test 4 (wide tree):        " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 5: Deep chain ---
        // 1 → 2 → 3 → 4
        {
            total++;
            Node n4 = new Node(4);
            Node n3 = new Node(3, Arrays.asList(n4));
            Node n2 = new Node(2, Arrays.asList(n3));
            Node root = new Node(1, Arrays.asList(n2));

            List<List<Integer>> result = levelOrder(root);
            List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(1),
                Arrays.asList(2),
                Arrays.asList(3),
                Arrays.asList(4)
            );

            boolean ok = result != null && result.equals(expected);
            System.out.println("Test 5 (deep chain):       " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        System.out.println("\nResult: " + passed + "/" + total + " passed");
    }
}
