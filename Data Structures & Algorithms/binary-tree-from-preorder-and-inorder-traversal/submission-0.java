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
   int p = 0; // class field
Map<Integer, Integer> pos = new HashMap<>();
TreeNode buildTree(int[] pre, int[] in) {
for (int i = 0; i < in.length; i++) pos.put(in[i], i);
return build(pre, 0, in.length - 1);
}
TreeNode build(int[] pre, int lo, int hi) {
if (lo > hi) return null;
TreeNode n = new TreeNode(pre[p++]);
int m = pos.get(n.val);
n.left = build(pre, lo, m - 1);
n.right = build(pre, m + 1, hi);
return n;
}
}
