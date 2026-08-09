/*
 * 136. Single Number  [Easy]
 * https://leetcode.com/problems/single-number/
 * Tags: Array, Bit Manipulation
 * Runtime: 11 ms | Memory: 47.4 MB | Lang: java
 * Submitted: 2026-07-17  (id 2071576578)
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
//most basic one, not the best SC
