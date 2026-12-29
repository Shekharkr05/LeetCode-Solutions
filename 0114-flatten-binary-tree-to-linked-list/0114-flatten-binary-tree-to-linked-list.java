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
    public void flatten(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        if(root==null)return;
        pre(root,q);
        TreeNode curr=q.poll();
       
        while(!q.isEmpty()){
         curr.left=null;
         curr.right=q.poll();
         curr=curr.right;
        }
    }
    void pre(TreeNode root,Queue<TreeNode> q){
        if(root==null)return;
        q.offer(root);
        pre(root.left,q);
        pre(root.right,q);
    }
}