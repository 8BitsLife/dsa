/*
 * 637. Average of Levels in Binary Tree  [Easy]
 * https://leetcode.com/problems/average-of-levels-in-binary-tree/
 * Tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: 2 ms | Memory: 48.6 MB | Lang: java
 * Submitted: 2026-07-14  (id 2066715086)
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
        Queue<TreeNode> queue=new ArrayDeque<TreeNode>();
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
                TreeNode now=queue.poll();
                if(now.left != null)
                    queue.offer(now.left);
                if(now.right != null)
                    queue.offer(now.right);
                sum=sum+now.val;
            }
            avg=sum/queueLen;
            ans.add(avg);
        }
        return ans;
    }
}
//easy bois 
//made 3ms to 2ms ahhhhhhh
//LinkedList to ArrayDeque
