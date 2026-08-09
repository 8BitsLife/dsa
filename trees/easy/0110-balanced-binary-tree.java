/*
 * 110. Balanced Binary Tree  [Easy]
 * https://leetcode.com/problems/balanced-binary-tree/
 * Tags: Tree, Depth-First Search, Binary Tree
 * Runtime: 0 ms | Memory: 45.6 MB | Lang: java
 * Submitted: 2026-07-25  (id 2080266296)
 */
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
class Solution 
{
    public boolean isBalanced(TreeNode root) 
    {
        if(isBal(root)!=-1) return true;
        else return false;
    }
    private int isBal(TreeNode root)
    {
        if(root==null)
            return 0;
        int l=isBal(root.left);
        if(l==-1) return -1;
        int r=isBal(root.right);
        if(r==-1) return -1;

        if(Math.abs(l-r)>1)
        return -1;

        return Math.max(l,r)+1;
    }
}
//lol
