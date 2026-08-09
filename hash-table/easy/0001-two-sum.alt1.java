/*
 * 1. Two Sum  [Easy]
 * https://leetcode.com/problems/two-sum/
 * Tags: Array, Hash Table
 * Runtime: 64 ms | Memory: 47 MB | Lang: java
 * Submitted: 2026-03-12  (id 1946353216)  [earlier version kept for comparison]
 */
class Solution 
{
    public int[] twoSum(int[] nums, int target) 
    {
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]+nums[j]==target)
                {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }
}
//brute force route very not gajanan
