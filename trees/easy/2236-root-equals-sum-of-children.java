/*
 * 2236. Root Equals Sum of Children  [Easy]
 * https://leetcode.com/problems/root-equals-sum-of-children/
 * Tags: Tree, Binary Tree
 * Runtime: 0 ms | Memory: 43.1 MB | Lang: java
 * Submitted: 2026-07-24  (id 2078953619)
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
    public boolean checkTree(TreeNode root)
    {
        return root.val==root.left.val+root.right.val;
    }
}
//why is this even a freaking question broooooo
