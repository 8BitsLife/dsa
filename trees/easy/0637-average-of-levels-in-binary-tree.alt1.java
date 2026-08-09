/*
 * 637. Average of Levels in Binary Tree  [Easy]
 * https://leetcode.com/problems/average-of-levels-in-binary-tree/
 * Tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: 3 ms | Memory: 48.3 MB | Lang: java
 * Submitted: 2026-07-13  (id 2066713274)  [earlier version kept for comparison]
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
    public List<Double> averageOfLevels(TreeNode root) 
    {
        Queue<TreeNode> queue=new LinkedList<TreeNode>();
        List<Double> ans=new ArrayList<>();
        if(root==null)
            return ans;
        queue.offer(root);

        while(!queue.isEmpty())
        {
            double sum=0.0;
            double avg;
            int queueLen = queue.size();
            for(int i=0; i<queueLen; i++)
            {
                if(queue.peek().left != null)
                    queue.offer(queue.peek().left);
                if(queue.peek().right != null)
                    queue.offer(queue.peek().right);
                sum=sum+queue.poll().val;
            }
            avg=sum/queueLen;
            ans.add(avg);
        }
        return ans;
    }
}
//easy bois
