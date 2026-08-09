/*
 * 1464. Maximum Product of Two Elements in an Array  [Easy]
 * https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/
 * Tags: Array, Sorting, Heap (Priority Queue)
 * Runtime: 1 ms | Memory: 44.3 MB | Lang: java
 * Submitted: 2026-07-27  (id 2083921621)  [earlier version kept for comparison]
 */
class Solution 
{
    public int maxProduct(int[] nums) 
    {
        int first=0, second=0;

        for(int num:nums)
        {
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
