/*
 * 46. Permutations  [Medium]
 * https://leetcode.com/problems/permutations/
 * Tags: Array, Backtracking
 * Runtime: 1 ms | Memory: 45.7 MB | Lang: java
 * Submitted: 2026-07-05  (id 2057174711)
 */
class Solution 
{
    public List<List<Integer>> permute(int[] nums) 
    {
        List<List<Integer>> ans = new ArrayList<>();
        recurPerApproach2(0, nums, ans);
        return ans;
    }
    void recurPerApproach2(int idx, int[] nums, List<List<Integer>> ans)
    {
        if(idx==nums.length)
        {
            List<Integer> curr=new ArrayList<>();
            for(int i=0; i<nums.length; i++)
                curr.add(nums[i]);
            ans.add(new ArrayList<>(curr));
        }
        for(int i=idx; i<nums.length; i++)
        {
            swap(i, idx, nums);
            recurPerApproach2(idx+1, nums, ans);
            swap(i, idx, nums);
        }
    }
    void swap(int l, int r, int[] nums)
    {
        int temp=nums[l];
        nums[l]=nums[r];
        nums[r]=temp;
    }
}

//Approach 2 -- with Moving idx and swappinf as we move
