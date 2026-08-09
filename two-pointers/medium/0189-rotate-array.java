/*
 * 189. Rotate Array  [Medium]
 * https://leetcode.com/problems/rotate-array/
 * Tags: Array, Math, Two Pointers
 * Runtime: 2 ms | Memory: 57.2 MB | Lang: java
 * Submitted: 2025-08-15  (id 1736647077)
 */
class Solution 
{
    public void rotate(int[] nums, int k) 
    {
        k=k%nums.length;
        int l=0;
        int arr[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            if(i+k>=nums.length)
            arr[l++]=nums[i];
            else
            arr[i+k]=nums[i];
        }
        for(int i=0;i<nums.length;i++)
        nums[i]=arr[i];
    }
}
