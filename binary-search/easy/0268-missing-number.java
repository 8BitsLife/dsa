/*
 * 268. Missing Number  [Easy]
 * https://leetcode.com/problems/missing-number/
 * Tags: Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting
 * Runtime: 0 ms | Memory: 47.1 MB | Lang: java
 * Submitted: 2026-07-17  (id 2071509137)
 */
class Solution 
{
    public int missingNumber(int[] nums) 
    {
        int xor=0;
        for(int i=0; i<=nums.length; i++)
        {
            xor=xor^i;
        }
        for(int i:nums)
        {
            xor=xor^i;
        }
        return xor;
    }
}
//man who ever found XOR was a genius
