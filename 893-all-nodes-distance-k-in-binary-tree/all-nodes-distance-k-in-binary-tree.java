/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
import java.util.*;
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> p = new HashMap<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode cur = q.poll();
            if (cur.left != null) {
                p.put(cur.left, cur);
                q.offer(cur.left);
            }
            if (cur.right != null) {
                p.put(cur.right, cur);
                q.offer(cur.right);
            }
        }

        Set<TreeNode> v = new HashSet<>();
        q.offer(target);
        v.add(target);
        int d = 0;

        while (!q.isEmpty()) {
            int s = q.size();
            if (d == k) {
                List<Integer> res = new ArrayList<>();
                for (TreeNode n : q) {
                    res.add(n.val);
                }
                return res;
            }
            for (int i = 0; i < s; i++) {
                TreeNode cur = q.poll();
                if (cur.left != null && !v.contains(cur.left)) {
                    v.add(cur.left);
                    q.offer(cur.left);
                }
                if (cur.right != null && !v.contains(cur.right)) {
                    v.add(cur.right);
                    q.offer(cur.right);
                }
                TreeNode par = p.get(cur);
                if (par != null && !v.contains(par)) {
                    v.add(par);
                    q.offer(par);
                }
            }
            d++;
        }

        return new ArrayList<>();
    }
}