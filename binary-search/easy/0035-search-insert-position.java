/*
 * 35. Search Insert Position  [Easy]
 * https://leetcode.com/problems/search-insert-position/
 * Tags: Array, Binary Search
 * Runtime: 0 ms | Memory: 42.9 MB | Lang: java
 * Submitted: 2025-08-15  (id 1736111538)
 */
class Solution 
{
    public int searchInsert(int[] nums, int target) 
    {
        int end=nums.length-1,start=0,mid;
        while(end>=start)
        {
            mid=(start+end)/2;
            if(nums[mid]==target)
            return mid;
            else if(nums[mid]<target)
            start=mid+1;
            else
            end=mid-1;
        }
        return start;
    }
}
