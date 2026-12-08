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
    private int search(int[] postorder, int val, int left, int right) {
        for (int i = left; i <= right; i++) {
            if (postorder[i] == val) {
                return i;
            }
        }
        return -1;
    }

    private TreeNode helper(int[] preorder, int[] postorder, int[] preIdx, int left, int right) {
        if (left > right) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[preIdx[0]]);
        preIdx[0]++;

        if (left == right) {
            return root;
        }

        // preorder[preIdx[0]] is the root of the left subtree
        int idx = search(postorder, preorder[preIdx[0]], left, right);

        // Left subtree spans [left, idx], right subtree spans [idx + 1, right - 1]
        root.left = helper(preorder, postorder, preIdx, left, idx);
        root.right = helper(preorder, postorder, preIdx, idx + 1, right - 1);

        return root;
    }

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        int[] preIdx = { 0 };
        return helper(preorder, postorder, preIdx, 0, postorder.length - 1);
    }
}
