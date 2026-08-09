/*
 * 47. Permutations II  [Medium]
 * https://leetcode.com/problems/permutations-ii/
 * Tags: Array, Backtracking, Sorting
 * Runtime: 33 ms | Memory: 47.1 MB | Lang: java
 * Submitted: 2026-07-04  (id 2055844312)
 */
class Solution 
{
    public List<List<Integer>> permuteUnique(int[] nums) 
    {
        HashSet<List<Integer>> ans=new HashSet<>();
        List<Integer> ds=new ArrayList<>();
        boolean freq[] = new boolean[nums.length];
        recurPer(nums,ds,ans,freq);

        List<List<Integer>> newans = new ArrayList<>(ans);
        return newans;
    }

    void recurPer(int[] nums, List<Integer> curr, HashSet<List<Integer>> ans, boolean[] check)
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

//This is a kind of brute force approach, what i did is copied what i did in Permutations 1 and used Hashset of List instead of List of List so that it will just store unique Lists of permutations, ill try next approach with a better one lol
