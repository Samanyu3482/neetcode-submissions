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
        List<List<Integer>> list = new ArrayList<>();
        if (root == null) {
            return list;
        }

        List<Integer> lst = new ArrayList<>();
        
        Queue<TreeNode> q2 = new LinkedList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        q2.add(root);
        q2.add(null);
        while(!q.isEmpty()) {
            TreeNode curr = q.remove();
            if(curr == null) {
                if (!q.isEmpty()) {
                    q.add(null);
                    q2.add(null);
                }
                continue;
            }
            if(curr.left != null) {
                q.add(curr.left);
                q2.add(curr.left);
            }

            if(curr.right != null) {
                q.add(curr.right);
                q2.add(curr.right);
            }
        }
        
        while(!q2.isEmpty()) {
            TreeNode curr = q2.remove();
            if(curr == null) {
                list.add(lst);
                lst = new ArrayList<>();
                continue;
            }
            else{
                lst.add(curr.val);
            }
        }

        return list;
    }
}
