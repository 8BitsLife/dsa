/*
 * 268. Missing Number  [Easy]
 * https://leetcode.com/problems/missing-number/
 * Tags: Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting
 * Runtime: 6 ms | Memory: 47.6 MB | Lang: java
 * Submitted: 2026-07-17  (id 2071506973)  [earlier version kept for comparison]
 */
class Solution 
{
    public int missingNumber(int[] nums) 
    {
        int n=nums.length;
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0; i<=n; i++)
        {
            map.put(i, 0);
        }
        for(int i=0; i<n; i++)
        {
            map.put(nums[i], 1);
        }
        for(Map.Entry<Integer ,Integer> entry: map.entrySet())
        {
            if(entry.getValue()==0)
                return entry.getKey();
        }
        return 0;
    }
}
//i mean the TC is O(n) but hashmap still consumes up space complexity
