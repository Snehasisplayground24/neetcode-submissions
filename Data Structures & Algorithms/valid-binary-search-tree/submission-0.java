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
        return ok(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
         boolean ok(TreeNode n , long low , long high){
            if(n == null) return true;
            if(n.val <= low || n.val >= high) return false;
            return ok(n.left, low, n.val) && ok(n.right,n.val,high);
        
    }
}
