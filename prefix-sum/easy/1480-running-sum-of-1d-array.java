/*
 * 1480. Running Sum of 1d Array  [Easy]
 * https://leetcode.com/problems/running-sum-of-1d-array/
 * Tags: Array, Prefix Sum
 * Runtime: 0 ms | Memory: 42.7 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737066582)
 */
class Solution 
{
    public int[] runningSum(int[] nums) 
    {
        int ans[]=new int[nums.length];
        ans[0]=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            ans[i]=ans[i-1]+nums[i];
        }
        return ans;
    }
}
