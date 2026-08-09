/*
 * 662. Maximum Width of Binary Tree  [Medium]
 * https://leetcode.com/problems/maximum-width-of-binary-tree/
 * Tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: 1 ms | Memory: 45.2 MB | Lang: java
 * Submitted: 2026-07-29  (id 2086641067)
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
class Pair
{
    TreeNode node;
    long idx;
    Pair(TreeNode node, long idx)
    {
        this.node=node;
        this.idx=idx;
    }
}
class Solution 
{
    public int widthOfBinaryTree(TreeNode root) 
    {
        if(root==null)
            return 0;
        Queue<Pair> queue=new LinkedList<>();
        queue.offer(new Pair(root,0));

        int ans=0;

        while(!queue.isEmpty())
        {
            int size=queue.size();
            long min=queue.peek().idx;
            long first=0,last=0;

            for(int i=0; i<size; i++)
            {
                Pair curr=queue.poll();
                long idx=curr.idx-min;

                if(i==0)
                    first=idx;
                if(i==size-1)
                    last=idx;
                
                if(curr.node.left!=null)
                {
                    queue.offer(new Pair(curr.node.left, 2*idx+1));
                }
                if(curr.node.right!=null)
                {
                    queue.offer(new Pair(curr.node.right, 2*idx+2));
                }
            }
            ans=Math.max(ans, (int)(last-first+1));
        }
        return ans;
    }
}
//a solution which reduces value to minimum to reduce chances of stack overflow
//its like 8 - 2 is equivalent to (8-2) - (2-2) which is 6 - 0 
//so we reduce the value by minimum value
