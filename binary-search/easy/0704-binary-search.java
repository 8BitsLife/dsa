/*
 * 704. Binary Search  [Easy]
 * https://leetcode.com/problems/binary-search/
 * Tags: Array, Binary Search
 * Runtime: 0 ms | Memory: 45.6 MB | Lang: java
 * Submitted: 2025-08-15  (id 1736032470)
 */
class Solution 
{
    public int search(int[] nums, int target) 
    {
        int mid,end=nums.length-1,start=0;

        while(end>=start)
        {
            mid=(start+end)/2;
            if(nums[mid]==target)
            return mid;
            else if(nums[mid]>target)
            end=mid-1;
            else
            start=mid+1;
        }
        return -1;
    }
}
