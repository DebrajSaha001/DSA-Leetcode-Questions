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
class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<>();
        dfs(root, "", result);
        return result;
    }

    private void dfs(TreeNode root, String path, List<String> result) {
        if (root == null)
            return;

        // Add current node to path
        if (path.isEmpty())
            path = String.valueOf(root.val);
        
        else
            path += "->" + root.val;

        // Check whether current node is a leaf
        if (root.left == null && root.right == null) {
            result.add(path);
            return;
        }

        // Explore left and right subtrees
        dfs(root.left, path, result);
        dfs(root.right, path, result);
    }
}