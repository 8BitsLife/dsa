/*
 * 222. Count Complete Tree Nodes  [Medium]
 * https://leetcode.com/problems/count-complete-tree-nodes/
 * Tags: Binary Search, Bit Manipulation, Tree, Binary Tree
 * Runtime: 0 ms | Memory: 49.7 MB | Lang: java
 * Submitted: 2026-08-03  (id 2093262105)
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
    public int countNodes(TreeNode root) 
    {
        if(root==null)
            return 0;
        int left=getHL(root);
        int right=getHR(root);

        if(left==right)
            return ((2<<left)-1);
        else
            return countNodes(root.left)+countNodes(root.right)+1;
    }

    public int getHL(TreeNode root)
    {
        int count=0;
        while(root.left!=null)
        {
            count++;
            root=root.left;
        }
        return count;
    }
    public int getHR(TreeNode root)
    {
        int count=0;
        while(root.right!=null)
        {
            count++;
            root=root.right;
        }
        return count;
    }
}
//uses maths for a optimal solution, im getting tired btw lol
