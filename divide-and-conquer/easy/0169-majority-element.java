/*
 * 169. Majority Element  [Easy]
 * https://leetcode.com/problems/majority-element/
 * Tags: Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm
 * Runtime: 9 ms | Memory: 52.8 MB | Lang: java
 * Submitted: 2026-07-11  (id 2063832403)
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
//done by storing similar values in a hashmap as keys and appending their value by 1 , easy lol
