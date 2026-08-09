/*
 * 543. Diameter of Binary Tree  [Easy]
 * https://leetcode.com/problems/diameter-of-binary-tree/
 * Tags: Tree, Depth-First Search, Binary Tree, DP on Trees
 * Runtime: 0 ms | Memory: 46.9 MB | Lang: java
 * Submitted: 2026-07-21  (id 2075672508)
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
    public int diameterOfBinaryTree(TreeNode root) 
    {
        int[] diameter=new int[1];
        height(root, diameter);
        return diameter[0];
    }
    private int height(TreeNode node, int[] diameter)
    {
        if(node==null)
            return 0;
        int l=height(node.left, diameter);
        int r=height(node.right, diameter);
        diameter[0]=Math.max(diameter[0], l+r);

        return 1 + Math.max(l, r);
    }
}
//using logic of maximum depth in bt
