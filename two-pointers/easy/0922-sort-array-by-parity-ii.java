/*
 * 922. Sort Array By Parity II  [Easy]
 * https://leetcode.com/problems/sort-array-by-parity-ii/
 * Tags: Array, Two Pointers, Sorting
 * Runtime: 2 ms | Memory: 47.1 MB | Lang: java
 * Submitted: 2025-08-10  (id 1730352466)
 */
class Solution 
{
    public int[] sortArrayByParityII(int[] nums) 
    {
        int j=0;
        int k=1;
        int a[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2==0)
            {
                a[j]=nums[i];
                j+=2;
            }
            else
            {
                a[k]=nums[i];
                k+=2;
            }
        }
        return a;        
    }
}
//lol
