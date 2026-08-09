/*
 * 977. Squares of a Sorted Array  [Easy]
 * https://leetcode.com/problems/squares-of-a-sorted-array/
 * Tags: Array, Two Pointers, Sorting
 * Runtime: 1 ms | Memory: 47.4 MB | Lang: java
 * Submitted: 2025-08-10  (id 1730394136)
 */
class Solution 
{
    public int[] sortedSquares(int[] nums) 
    {
        int a[]=new int[nums.length];
        int start=0;
        int end=nums.length-1;
        int idx=nums.length-1;
        for(int i=0;i<nums.length;i++)
        {
            if(start==end)
            {
                a[idx--]=nums[start]*nums[start];
                break;
            }
            else if(start>end)
            {
                break;
            }
            else if((nums[start]*nums[start])>(nums[end]*nums[end]))
            {
                a[idx--]=nums[start]*nums[start];
                start++;
            }
            else
            {
                a[idx--]=nums[end]*nums[end];
                end--;
            }
        }
        return a;
    }
}
//simple and easiest solution beating 100% time complexity
