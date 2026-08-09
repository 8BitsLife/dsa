/*
 * 1. Two Sum  [Easy]
 * https://leetcode.com/problems/two-sum/
 * Tags: Array, Hash Table
 * Runtime: 2 ms | Memory: 47.5 MB | Lang: java
 * Submitted: 2026-07-07  (id 2059658430)
 */
class Solution 
{
    public int[] twoSum(int[] nums, int target) 
    {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++)
        {
            int left=target-nums[i];

            if(map.containsKey(left))
            {
                return new int[]{i, map.get(left)};
            }
            else
            {
                map.put(nums[i],i);
            }
        }
        return new int[]{};
    }
}

//Better Approach- Using HashMap
//Can do Two Pointer but yaar uskeliye sorted array chahiye pehle se hi sad life
