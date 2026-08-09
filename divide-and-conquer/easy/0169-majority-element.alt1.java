/*
 * 169. Majority Element  [Easy]
 * https://leetcode.com/problems/majority-element/
 * Tags: Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm
 * Runtime: 11 ms | Memory: 52.8 MB | Lang: java
 * Submitted: 2026-07-11  (id 2063831584)  [earlier version kept for comparison]
 */
class Solution 
{
    public int majorityElement(int[] nums) 
    {
        int len=nums.length;
        len=len/2;
        Map<Integer, Integer> map=new HashMap<>();
        for(int i:nums)
        {
            map.merge(i, 1, Integer::sum);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) 
        {
            if(entry.getValue() > len)
                return entry.getKey();
        }
        return 0;
    }
}
