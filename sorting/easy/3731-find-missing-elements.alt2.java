/*
 * 3731. Find Missing Elements  [Easy]
 * https://leetcode.com/problems/find-missing-elements/
 * Tags: Array, Hash Table, Sorting
 * Runtime: 6 ms | Memory: 47.2 MB | Lang: java
 * Submitted: 2026-07-17  (id 2071538074)  [earlier version kept for comparison]
 */
class Solution 
{
    public List<Integer> findMissingElements(int[] nums) 
    {
        Arrays.sort(nums);
        List<Integer> list=new ArrayList<>();
        for(int i=0; i<nums.length-1; i++)
        {
            int start=nums[i];
            int end=nums[i+1];
            if(start+1 == end)
                continue;
            else
            {
                while(start<end-1)
                {
                    list.add(++start);
                }
            }
        }
        return list;
    }
}
//n*logn TC
