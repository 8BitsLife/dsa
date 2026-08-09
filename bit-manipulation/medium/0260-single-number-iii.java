/*
 * 260. Single Number III  [Medium]
 * https://leetcode.com/problems/single-number-iii/
 * Tags: Array, Bit Manipulation
 * Runtime: 6 ms | Memory: 47.6 MB | Lang: java
 * Submitted: 2026-07-18  (id 2071975126)
 */
class Solution 
{
    public int[] singleNumber(int[] nums) 
    {
        int ans[]=new int[2];
        int k=0;
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int num:nums)
            map.merge(num, 1, Integer::sum);
        for(Map.Entry<Integer, Integer> entry: map.entrySet())
        {
            if(entry.getValue()==1)
                ans[k++]=entry.getKey();
        }
        return ans;
    }
}
//damn gng i just did single no 1, 2 and 3 with the same ans optimizing them a bit but yeah will implement a XOR gate one next as thats better SC
