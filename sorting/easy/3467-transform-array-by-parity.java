/*
 * 3467. Transform Array by Parity  [Easy]
 * https://leetcode.com/problems/transform-array-by-parity/
 * Tags: Array, Sorting, Counting
 * Runtime: 1 ms | Memory: 45.2 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737847897)
 */
class Solution 
{
    public int[] transformArray(int[] nums) 
    {
        int ans[]=new int[nums.length];
        int start=0;
        int end=nums.length-1;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2==0)
            ans[start++]=0;//adding plus auto sorting
            else
            ans[end--]=1;
        }
        return ans;
    }
}
