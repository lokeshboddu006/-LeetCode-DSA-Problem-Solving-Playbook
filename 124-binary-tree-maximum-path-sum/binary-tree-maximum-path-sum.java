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
    int res = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        int s = mps(root);
        return res;
    }
    int mps(TreeNode root){
        if(root==null) return 0;
        int ls = Math.max(0,mps(root.left));
        int rs = Math.max(0,mps(root.right));
        int sp = Math.max(ls,rs)+root.val;
        res = Math.max(res,Math.max(sp,ls+rs+root.val));
        return sp;
    }
}