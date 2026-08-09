/*
 * 94. Binary Tree Inorder Traversal  [Easy]
 * https://leetcode.com/problems/binary-tree-inorder-traversal/
 * Tags: Stack, Tree, Depth-First Search, Binary Tree
 * Runtime: 0 ms | Memory: 43.1 MB | Lang: java
 * Submitted: 2026-07-12  (id 2064885026)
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
    public List<Integer> inorderTraversal(TreeNode root) 
    {
        List<Integer> res=new ArrayList<>();
        Stack<TreeNode> stack=new Stack<>();
        TreeNode curr=root;
        while(true)
        {
            if(curr!=null)
            {
                stack.push(curr);
                curr=curr.left;
            }
            else
            {
                if(stack.isEmpty())
                    break;
                curr=stack.pop();
                res.add(curr.val);
                curr=curr.right;
            }
        }
        return res;
    }

    //iterative way using stack
}
//recursiveeeeee wayyyyy
