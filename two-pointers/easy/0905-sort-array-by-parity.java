/*
 * 905. Sort Array By Parity  [Easy]
 * https://leetcode.com/problems/sort-array-by-parity/
 * Tags: Array, Two Pointers, Sorting
 * Runtime: 1 ms | Memory: 44.9 MB | Lang: java
 * Submitted: 2025-08-10  (id 1730340093)
 */
class Solution 
{
    public int[] sortArrayByParity(int[] nums) 
    {
        int l=nums.length-1;
        int j=0;
        int a[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2==0)
            a[j++]=nums[i];
            else
            a[l--]=nums[i];
        }
        return a;
    }
}
//can also be done in-place swapping.
