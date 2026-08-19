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
        if(root == null) return new ArrayList<>();
        List<List<Integer>> lst = new ArrayList<>();
        List<Integer> total = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);
        q.add(null);
        while(!q.isEmpty()) {
            TreeNode curr = q.remove();
            if(curr == null){
                lst.add(total);
                total = new ArrayList<>();
                if(!q.isEmpty()){
                    q.add(null);
                    
                }
                
                continue;
                
            }else{
                total.add(curr.val);
            }
            if(curr.left != null) {
                q.add(curr.left);
            }
            if(curr.right != null) {
                q.add(curr.right);
            }

        }

        return lst;
    }
}
