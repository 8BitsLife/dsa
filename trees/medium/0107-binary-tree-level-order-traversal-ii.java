/*
 * 107. Binary Tree Level Order Traversal II  [Medium]
 * https://leetcode.com/problems/binary-tree-level-order-traversal-ii/
 * Tags: Tree, Breadth-First Search, Binary Tree
 * Runtime: 1 ms | Memory: 44.4 MB | Lang: java
 * Submitted: 2026-07-13  (id 2066171964)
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
    public List<List<Integer>> levelOrderBottom(TreeNode root) 
    {
        Queue<TreeNode> queue=new LinkedList<TreeNode>();
        List<List<Integer>> list=new LinkedList<List<Integer>>();
        if(root==null)
            return list;
        queue.offer(root);

        while(!queue.isEmpty())
        {
            int lvl=queue.size();
            List<Integer> sub=new LinkedList<Integer>();

            for(int i=0; i<lvl; i++)
            {
                if(queue.peek().left != null)
                    queue.offer(queue.peek().left);
                if(queue.peek().right != null)
                    queue.offer(queue.peek().right);
                sub.add(queue.poll().val);
            }
            list.add(sub);
        }
        return list.reversed();
    }
}

//sorry leetcode lol, just reversed my return list in Level Order Traversal II
//but will submit a recursion based answer next
