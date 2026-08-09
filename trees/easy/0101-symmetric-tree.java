/*
 * 101. Symmetric Tree  [Easy]
 * https://leetcode.com/problems/symmetric-tree/
 * Tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: 0 ms | Memory: 44 MB | Lang: java
 * Submitted: 2026-07-28  (id 2085393037)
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
    public boolean isSymmetric(TreeNode root) 
    {
        if(root==null)
            return true;
        return isSym(root.left, root.right);
    }

    private boolean isSym(TreeNode left, TreeNode right)
    {
        if(left==null||right==null)
            return left==right;
        if(left.val!=right.val)
            return false;
        return isSym(left.left, right.right) && isSym(left.right, right.left);
    }
}
//currently its 4:42 morning, and im fed up
