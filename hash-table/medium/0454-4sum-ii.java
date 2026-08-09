/*
 * 454. 4Sum II  [Medium]
 * https://leetcode.com/problems/4sum-ii/
 * Tags: Array, Hash Table
 * Runtime: 100 ms | Memory: 46.9 MB | Lang: java
 * Submitted: 2026-07-10  (id 2062767712)
 */
class Solution 
{
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) 
    {
        Map<Integer, Integer> map=new HashMap<>();
        int count=0;

        for(int k:nums3)
        {
            for(int l:nums4)
            {
                map.merge(k+l, 1, Integer::sum);
            }
        }

        for(int i:nums1)
        {
            for(int j:nums2)
            {
                count+=map.getOrDefault(-(i+j),0);
            }
        }
        return count;
    }
}
//optimized using hashing
//lesss goooo

//replace old func at line 12 to new java 8+ version of the function but faster
