import java.util.ArrayList;
import java.util.Arrays;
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

public class ConstructBinaryTreeFromPreorderAndInorder {
    private int preIdx;
    private Map<Integer, Integer> inorderIndexMap;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        preIdx = 0;
        inorderIndexMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderIndexMap.put(inorder[i], i);
        }
        return build(preorder, 0, inorder.length - 1);
    }

    private TreeNode build(int[] preorder, int inLeft, int inRight) {
        if (inLeft > inRight) {
            return null;
        }

        int rootVal = preorder[preIdx++];
        TreeNode root = new TreeNode(rootVal);
        int inMid = inorderIndexMap.get(rootVal);

        root.left = build(preorder, inLeft, inMid - 1);
        root.right = build(preorder, inMid + 1, inRight);

        return root;
    }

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

    public static void main(String[] args) {
        ConstructBinaryTreeFromPreorderAndInorder solution = new ConstructBinaryTreeFromPreorderAndInorder();

        int[] pre1 = {3, 9, 20, 15, 7};
        int[] in1 = {9, 3, 15, 20, 7};
        TreeNode root1 = solution.buildTree(pre1, in1);
        System.out.println("Test Case 1:");
        System.out.println("Preorder: " + Arrays.toString(pre1));
        System.out.println("Inorder:  " + Arrays.toString(in1));
        System.out.println("Level:    " + serializeLevelOrder(root1));
        System.out.println("Expected: [3, 9, 20, null, null, 15, 7]\n");

        int[] pre2 = {-1};
        int[] in2 = {-1};
        TreeNode root2 = solution.buildTree(pre2, in2);
        System.out.println("Test Case 2:");
        System.out.println("Preorder: " + Arrays.toString(pre2));
        System.out.println("Inorder:  " + Arrays.toString(in2));
        System.out.println("Level:    " + serializeLevelOrder(root2));
        System.out.println("Expected: [-1]");
    }
}