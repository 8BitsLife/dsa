/*
 * 144. Binary Tree Preorder Traversal  [Easy]
 * https://leetcode.com/problems/binary-tree-preorder-traversal/
 * Tags: Stack, Tree, Depth-First Search, Binary Tree
 * Runtime: 0 ms | Memory: 43.2 MB | Lang: java
 * Submitted: 2026-07-16  (id 2070071833)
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
    public List<Integer> preorderTraversal(TreeNode root) 
    {
        Stack<TreeNode> stack=new Stack<>();
        List<Integer> list=new ArrayList<>();
        if(root==null)
            return list;
        stack.push(root);

        while(!stack.isEmpty())
        {
            TreeNode curr=stack.pop();
            list.add(curr.val);

            if(curr.right!=null)
                stack.add(curr.right);
            if(curr.left!=null)
                stack.add(curr.left);
        }
        return list;
    }
}
//Iterative Stack Based Solution -less goooooo
