/*
 * 283. Move Zeroes  [Easy]
 * https://leetcode.com/problems/move-zeroes/
 * Tags: Array, Two Pointers
 * Runtime: 2 ms | Memory: 47.8 MB | Lang: java
 * Submitted: 2026-07-15  (id 2067948715)
 */
class Solution 
{
    public void moveZeroes(int[] nums) 
    {
        int snowLen=0;

        for(int i=0; i<nums.length; i++)
        {
            if(nums[i]==0)
            {
                snowLen++;
            }
            else if(snowLen>0)
            {
                int t=nums[i];
                nums[i]=0;
                nums[i-snowLen]=t;
            }
        }
    }
}

//inspired snowball solution lol
