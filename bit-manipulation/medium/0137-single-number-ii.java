/*
 * 137. Single Number II  [Medium]
 * https://leetcode.com/problems/single-number-ii/
 * Tags: Array, Bit Manipulation
 * Runtime: 6 ms | Memory: 46.1 MB | Lang: java
 * Submitted: 2026-07-17  (id 2071577375)
 */
class Solution 
{
    public int singleNumber(int[] nums) 
    {
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int num:nums)
            map.merge(num, 1, Integer::sum);
        for(Map.Entry<Integer, Integer> entry: map.entrySet())
        {
            if(entry.getValue()==1)
                return entry.getKey();
        }
        return 0;
    }
}
