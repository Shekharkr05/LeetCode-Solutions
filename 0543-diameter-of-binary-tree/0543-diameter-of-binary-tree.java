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
    int max=0;
    public int diameterOfBinaryTree(TreeNode root) {
        tree(root);
        return max;
    }
    int tree(TreeNode root){
        if(root==null)return 0;
        int l=tree(root.left);
        int r=tree(root.right);
        max=Math.max(max,l+r);
        return 1+Math.max(l,r);
    }
}