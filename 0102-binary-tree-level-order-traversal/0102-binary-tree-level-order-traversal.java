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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<List<Integer>> answer = new ArrayList<>();
        if(root == null) return answer;
        while(!queue.isEmpty()){
            int size = queue.size();
            List<Integer> test = new ArrayList<>();
            for(int i = 0; i < size; i++){
                TreeNode poped = queue.poll();
                if(poped.left != null){
                    queue.add(poped.left);
                }
                if(poped.right != null){
                    queue.add(poped.right);
                }
                test.add(poped.val);
            }
            answer.add(test);
        }
        return answer;
    }
}