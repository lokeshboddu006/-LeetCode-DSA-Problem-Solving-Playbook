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
    int mistakes = 0;
    TreeNode m1 = null, m2 = null, m3 = null, m4 = null, prev = null;

    public void recoverTree(TreeNode root) {
        fun(root);

        if (mistakes == 1) {
            swap(m1,m2);
        } else {
            swap(m1,m4);
        }
    }

    public void fun(TreeNode root) {
        if (root == null) return;

        fun(root.left);

        if (prev == null) {
            prev = root;
        } else {
            if (root.val < prev.val) {
                if (mistakes == 0) {
                    m1 = prev;
                    m2 = root;
                    mistakes++;
                } else {
                    m3 = prev;
                    m4 = root;
                    mistakes++;
                }
            }
            prev = root;
        }

        fun(root.right);
    }

    private void swap(TreeNode root1, TreeNode root2){
        int temp = root2.val;
        root2.val=root1.val;
        root1.val=temp;
    }
}