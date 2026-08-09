/*
 * 3151. Special Array I  [Easy]
 * https://leetcode.com/problems/special-array-i/
 * Tags: Array
 * Runtime: 0 ms | Memory: 43.2 MB | Lang: java
 * Submitted: 2025-08-15  (id 1736456433)
 */
class Solution 
{
    public boolean isArraySpecial(int[] nums) 
    {
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]%2==nums[i+1]%2)
            return false;
        }
        return true;
    }
}
