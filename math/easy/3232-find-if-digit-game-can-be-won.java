/*
 * 3232. Find if Digit Game Can Be Won  [Easy]
 * https://leetcode.com/problems/find-if-digit-game-can-be-won/
 * Tags: Array, Math
 * Runtime: 1 ms | Memory: 44 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737671204)
 */
class Solution 
{
    public boolean canAliceWin(int[] nums) 
    {
        int ssum=0;
        int dsum=0;

        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%10==nums[i])
            ssum+=nums[i];
            else
            dsum+=nums[i];
        }
        if(ssum==dsum)
        return false;
        else
        return true;
    }
}
