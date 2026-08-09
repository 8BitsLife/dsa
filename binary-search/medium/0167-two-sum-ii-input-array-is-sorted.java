/*
 * 167. Two Sum II - Input Array Is Sorted  [Medium]
 * https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 * Tags: Array, Two Pointers, Binary Search
 * Runtime: 2 ms | Memory: 48.7 MB | Lang: java
 * Submitted: 2026-07-07  (id 2059674027)
 */
class Solution 
{
    public int[] twoSum(int[] numbers, int target) 
    {
        int l=0;
        int r=numbers.length-1;
        
        while(l<r)
        {
            int sum=numbers[l]+numbers[r];
            if(sum==target)
            {
                return new int[]{l+1,r+1}; //as its 1 indexed lol
            }
            if(sum<target)
            {
                l++;
            }
            else
            {
                r--;
            }
        }
        return new int[]{};
    }
}
//used two pointers, yeah its underrated
