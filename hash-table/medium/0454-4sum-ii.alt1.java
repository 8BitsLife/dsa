/*
 * 454. 4Sum II  [Medium]
 * https://leetcode.com/problems/4sum-ii/
 * Tags: Array, Hash Table
 * Runtime: 110 ms | Memory: 46.9 MB | Lang: java
 * Submitted: 2026-07-10  (id 2062765103)  [earlier version kept for comparison]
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
                map.put(k+l,map.getOrDefault(k+l,0)+1);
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
