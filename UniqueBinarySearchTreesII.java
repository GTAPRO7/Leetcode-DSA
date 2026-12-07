import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class UniqueBinarySearchTreesII {
    private final Map<String, List<TreeNode>> memo = new HashMap<>();

    public List<TreeNode> generateTrees(int n) {
        memo.clear();
        if (n <= 0) {
            return Collections.emptyList();
        }
        return buildTrees(1, n);
    }

    private List<TreeNode> buildTrees(int start, int end) {
        String key = start + "," + end;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        List<TreeNode> trees = new ArrayList<>();
        if (start > end) {
            trees.add(null);
            memo.put(key, trees);
            return trees;
        }

        for (int rootVal = start; rootVal <= end; rootVal++) {
            List<TreeNode> leftTrees = buildTrees(start, rootVal - 1);
            List<TreeNode> rightTrees = buildTrees(rootVal + 1, end);

            for (TreeNode left : leftTrees) {
                for (TreeNode right : rightTrees) {
                    TreeNode root = new TreeNode(rootVal);
                    root.left = left;
                    root.right = right;
                    trees.add(root);
                }
            }
        }

        memo.put(key, trees);
        return trees;
    }

    // Serializes a BST into LeetCode-style level-order list (trimming trailing nulls)
    private static List<String> serializeLevelOrder(TreeNode root) {
        List<String> out = new ArrayList<>();
        if (root == null) {
            return out;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode curr = queue.poll();
            if (curr == null) {
                out.add("null");
            } else {
                out.add(String.valueOf(curr.val));
                queue.offer(curr.left);
                queue.offer(curr.right);
            }
        }

        int lastNonNull = out.size() - 1;
        while (lastNonNull >= 0 && out.get(lastNonNull).equals("null")) {
            lastNonNull--;
        }

        return out.subList(0, lastNonNull + 1);
    }

    private static void printTrees(String label, List<TreeNode> trees) {
        System.out.println(label + " (count = " + trees.size() + "):");
        for (TreeNode tree : trees) {
            System.out.println("  " + serializeLevelOrder(tree));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        UniqueBinarySearchTreesII solution = new UniqueBinarySearchTreesII();

        printTrees("Test Case 1 (n = 3)", solution.generateTrees(3));

        printTrees("Test Case 2 (n = 1)", solution.generateTrees(1));

        printTrees("Test Case 3 (n = 2)", solution.generateTrees(2));
    }
}