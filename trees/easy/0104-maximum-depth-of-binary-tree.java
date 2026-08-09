/*
 * 104. Maximum Depth of Binary Tree  [Easy]
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/
 * Tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: 0 ms | Memory: 47 MB | Lang: java
 * Submitted: 2026-08-02  (id 2091932306)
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
    public int maxDepth(TreeNode root) 
    {
        if(root==null)
            return 0;
        int left=maxDepth(root.left);
        int right=maxDepth(root.right);

        return 1+Math.max(left, right);
    }
}
//tried a better one but failed ig
