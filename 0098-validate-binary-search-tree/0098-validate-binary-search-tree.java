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
    public boolean isValidBST(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        helper(root, result);
        boolean isBST= true;
        int prev = result.get(0);
        for(int i = 1; i < result.size(); i++){
            if(result.get(i) <= prev){
                isBST = false;
            }
            prev = result.get(i);
        }
        return isBST;
    }
    private void helper(TreeNode root, List<Integer> result){
        if(root == null){
            return;
        }
        helper(root.left, result);
        result.add(root.val);
        helper(root.right, result);
    }
}