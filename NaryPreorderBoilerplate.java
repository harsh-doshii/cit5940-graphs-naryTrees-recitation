import java.util.*;

public class NaryPreorderBoilerplate {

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
     * Given the root of an n-ary tree, return the preorder traversal
     * of its nodes' values.
     *
     * Preorder = visit the node FIRST, then visit all children left to right.
     *
     * Example tree:
     *         1
     *       / | \
     *      2  3  4
     *     /|     |
     *    5 6     7
     *
     * Output: [1, 2, 5, 6, 3, 4, 7]
     *
     * You may implement this recursively or iteratively — your choice!
     *
     * @param root the root of the n-ary tree (may be null)
     * @return list of values in preorder
     */
    public static List<Integer> preorder(Node root) {
        // TODO: Your code here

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

            List<Integer> result = preorder(root);
            List<Integer> expected = Arrays.asList(1, 2, 5, 6, 3, 4, 7);

            boolean ok = result != null && result.equals(expected);
            System.out.println("Test 1 (standard tree):    " + (ok ? "PASS" : "FAIL"));
            if (!ok && result != null) {
                System.out.println("       Expected: " + expected);
                System.out.println("       Got:      " + result);
            }
            if (ok) passed++;
        }

        // --- Test 2: Single node ---
        {
            total++;
            Node root = new Node(42);
            List<Integer> result = preorder(root);
            List<Integer> expected = Arrays.asList(42);

            boolean ok = result != null && result.equals(expected);
            System.out.println("Test 2 (single node):      " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 3: Null root ---
        {
            total++;
            List<Integer> result = preorder(null);
            boolean ok = result != null && result.isEmpty();
            System.out.println("Test 3 (null root):        " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 4: Left-skewed (each node has one child) ---
        // 1 → 2 → 3 → 4
        {
            total++;
            Node n4 = new Node(4);
            Node n3 = new Node(3, Arrays.asList(n4));
            Node n2 = new Node(2, Arrays.asList(n3));
            Node root = new Node(1, Arrays.asList(n2));

            List<Integer> result = preorder(root);
            List<Integer> expected = Arrays.asList(1, 2, 3, 4);

            boolean ok = result != null && result.equals(expected);
            System.out.println("Test 4 (deep chain):       " + (ok ? "PASS" : "FAIL"));
            if (ok) passed++;
        }

        // --- Test 5: Wider tree ---
        //        1
        //    / | | \
        //   2  3 4  5
        //  /|    |
        // 6 7    8
        //        |
        //        9
        {
            total++;
            Node n6 = new Node(6);
            Node n7 = new Node(7);
            Node n9 = new Node(9);
            Node n8 = new Node(8, Arrays.asList(n9));
            Node n2 = new Node(2, Arrays.asList(n6, n7));
            Node n3 = new Node(3);
            Node n4 = new Node(4, Arrays.asList(n8));
            Node n5 = new Node(5);
            Node root = new Node(1, Arrays.asList(n2, n3, n4, n5));

            List<Integer> result = preorder(root);
            List<Integer> expected = Arrays.asList(1, 2, 6, 7, 3, 4, 8, 9, 5);

            boolean ok = result != null && result.equals(expected);
            System.out.println("Test 5 (wider tree):       " + (ok ? "PASS" : "FAIL"));
            if (!ok && result != null) {
                System.out.println("       Expected: " + expected);
                System.out.println("       Got:      " + result);
            }
            if (ok) passed++;
        }

        System.out.println("\nResult: " + passed + "/" + total + " passed");
    }
}
