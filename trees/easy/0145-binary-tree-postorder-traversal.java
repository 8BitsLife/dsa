/*
 * 145. Binary Tree Postorder Traversal  [Easy]
 * https://leetcode.com/problems/binary-tree-postorder-traversal/
 * Tags: Stack, Tree, Depth-First Search, Binary Tree
 * Runtime: 0 ms | Memory: 43.4 MB | Lang: java
 * Submitted: 2026-08-04  (id 2094517084)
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
    public List<Integer> postorderTraversal(TreeNode root) 
    {
        List<Integer> list=new ArrayList<>();
        postorder(root, list);
        return list;
    }
    void postorder(TreeNode curr, List<Integer> list)
    {
        if(curr==null)
            return;
        postorder(curr.left, list);
        postorder(curr.right, list);
        list.add(curr.val);
    }
}
//recursive sol was better
