/*
 * 46. Permutations  [Medium]
 * https://leetcode.com/problems/permutations/
 * Tags: Array, Backtracking
 * Runtime: 2 ms | Memory: 45.5 MB | Lang: java
 * Submitted: 2026-07-03  (id 2054995958)  [earlier version kept for comparison]
 */
class Solution 
{
    public List<List<Integer>> permute(int[] nums) 
    {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        boolean freq[] = new boolean[nums.length];
        recurPer(nums,ds,ans,freq);
        return ans;
    }

    void recurPer(int[] nums, List<Integer> curr, List<List<Integer>> ans, boolean[] check)
    {
        if(curr.size()==nums.length)
        {
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0; i<nums.length; i++)
        {
            if(!check[i])
            {
                check[i]=true;
                curr.add(nums[i]);
                recurPer(nums, curr, ans, check);
                curr.remove(curr.size()-1);
                check[i]=false;
            }
        } 
    }
}
