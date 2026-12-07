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
    private int search(int left, int right, int[] inorder, int val) {

        for (int i = right; i >= left; i--) {
            if (inorder[i] == val)
                return i;

        }
        return -1;
    }

    private TreeNode helper(int left, int right, int[] inorder, int[] postorder, int[] postindex) {

        if (right < left)
            return null;

        TreeNode root = new TreeNode(postorder[postindex[0]--]);

        if (right == left)
            return root;

        int inindex = search(left, right, inorder, root.val);

        root.right = helper(inindex + 1, right, inorder, postorder, postindex);
        root.left = helper(left, inindex - 1, inorder, postorder, postindex);

        return root;
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int[] postindex = { postorder.length - 1 };
        return helper(0, inorder.length - 1, inorder, postorder, postindex);
    }
}