/*
 * 896. Monotonic Array  [Easy]
 * https://leetcode.com/problems/monotonic-array/
 * Tags: Array
 * Runtime: 3 ms | Memory: 59.4 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737013888)
 */
class Solution 
{
    public boolean isMonotonic(int[] nums) 
    {
        boolean inc=true;
        boolean dec=true;

        for(int i=0;i<nums.length-1;i++)
        {
            if(!(nums[i]<=nums[i+1]))
            inc=false;
            else if(!(nums[i]>=nums[i+1]))
            dec=false;
        }
        if(inc||dec)
        return true;
        else
        return false;
    }
}
