package binary.trees;

import java.util.ArrayList;
import java.util.List;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class LC_0257_BinaryTreePaths {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> paths = new ArrayList<>();
        String start = String.valueOf(root.val);

        dfs(root, paths, start);
        return paths;
    }

    private void dfs(TreeNode root, List<String> paths, String path) {
        if (root.left == null && root.right == null) {
            paths.add(path);
            return;
        }

        if (root.left != null) {
            dfs(root.left, paths, path + "->" + String.valueOf(root.left.val));
        }
        if (root.right != null) {
            dfs(root.right, paths, path + "->" + String.valueOf(root.right.val));
        }
    }
}
