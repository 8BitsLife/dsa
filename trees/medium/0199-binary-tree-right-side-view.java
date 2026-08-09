/*
 * 199. Binary Tree Right Side View  [Medium]
 * https://leetcode.com/problems/binary-tree-right-side-view/
 * Tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: 0 ms | Memory: 43.6 MB | Lang: java
 * Submitted: 2026-07-26  (id 2082372992)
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
    public List<Integer> rightSideView(TreeNode root) 
    {
        List<Integer> list=new ArrayList<>();
        rightview(root, 0, list);
        return list;
    }
    private void rightview(TreeNode curr, int level, List<Integer> res)
    {
        if(curr==null)
            return;
        if(level==res.size())
            res.add(curr.val);
        rightview(curr.right, level+1, res);
        rightview(curr.left, level+1, res);
    }
}
//smart list size check to not count additional at same level, goated shit
