/*
 * 2529. Maximum Count of Positive Integer and Negative Integer  [Easy]
 * https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/
 * Tags: Array, Binary Search, Counting
 * Runtime: 0 ms | Memory: 44.9 MB | Lang: java
 * Submitted: 2025-08-15  (id 1736046247)
 */
class Solution 
{
    public int maximumCount(int[] nums) 
    {
        int idx,count=0,z=0;

        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<0)
            {
                count++;
                continue;
            }
            else if(nums[i]==0)
            z++;
            else
            break;
        }     
        return (int)Math.max(count,nums.length-count-z);   
    }
}
