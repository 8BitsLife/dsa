/*
 * 100. Same Tree  [Easy]
 * https://leetcode.com/problems/same-tree/
 * Tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: 0 ms | Memory: 42.8 MB | Lang: java
 * Submitted: 2026-07-30  (id 2088083136)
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
    public boolean isSameTree(TreeNode p, TreeNode q) 
    {
        if(p==null || q==null)
            return p==q;
        if(p.val!=q.val)
            return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
//simple preorder traversal
