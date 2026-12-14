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
    public boolean findTarget(TreeNode root, int k) {
        if(root == null) return false;
        ArrayList<Integer> list = new ArrayList<>();
        calulateSum(list,root);
        int left = 0;
        int right = list.size() - 1;

        while(left < right){
            if((list.get(left) + list.get(right))  == k){
                return true;
            }
            else if((list.get(left) + list.get(right)) < k){
                left++;
            }
            else{
                right--;
            }
        }

        return false;
        

    }
    private void calulateSum(ArrayList<Integer> list, TreeNode root){
        if(root == null) return;

        calulateSum(list,root.left);
        list.add(root.val);
        calulateSum(list,root.right);
    }

}