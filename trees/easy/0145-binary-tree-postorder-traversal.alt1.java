/*
 * 145. Binary Tree Postorder Traversal  [Easy]
 * https://leetcode.com/problems/binary-tree-postorder-traversal/
 * Tags: Stack, Tree, Depth-First Search, Binary Tree
 * Runtime: 1 ms | Memory: 43.3 MB | Lang: java
 * Submitted: 2026-08-04  (id 2094516226)  [earlier version kept for comparison]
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
        List<Integer> list = new ArrayList<>();

        if(root == null)
            return list;

        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();

        stack1.push(root);

        while(!stack1.isEmpty())
        {
            TreeNode curr = stack1.pop();
            stack2.push(curr);

            if(curr.left != null)
                stack1.push(curr.left);

            if(curr.right != null)
                stack1.push(curr.right);
        }

        while(!stack2.isEmpty())
        {
            list.add(stack2.pop().val);
        }

        return list;
    }
}
//recursive sol to stack sol brooooooo, this is why recursion sometimes help
