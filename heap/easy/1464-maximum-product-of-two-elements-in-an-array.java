/*
 * 1464. Maximum Product of Two Elements in an Array  [Easy]
 * https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/
 * Tags: Array, Sorting, Heap (Priority Queue)
 * Runtime: 0 ms | Memory: 44.4 MB | Lang: java
 * Submitted: 2026-07-27  (id 2083922656)
 */
class Solution 
{
    public int maxProduct(int[] nums) 
    {
        int first=0, second=0;

        for(int i=0; i<nums.length; i++)
        {
            int num=nums[i];

            if(num>first)
            {
                second=first;
                first=num;
            }
            else if(num>second)
            {
                second=num;
            }
        }
        return (first-1)*(second-1);
    }
}
//second largest element optimizedddddd
