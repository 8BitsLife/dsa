/*
 * 3731. Find Missing Elements  [Easy]
 * https://leetcode.com/problems/find-missing-elements/
 * Tags: Array, Hash Table, Sorting
 * Runtime: 2 ms | Memory: 46.7 MB | Lang: java
 * Submitted: 2026-07-17  (id 2071572946)  [earlier version kept for comparison]
 */
class Solution 
{
    public List<Integer> findMissingElements(int[] nums) 
    {
        List<Integer> list=new ArrayList<>();
        boolean check[]=new boolean[101];
        int min=nums[0];
        int max=nums[0];
        for(int i=0; i<nums.length; i++)
        {
            check[nums[i]]=true;
            if(nums[i]>max)
                max=nums[i];
            if(nums[i]<min)
                min=nums[i];
        }


        for(int i=min; i<=max; i++)
        {
            if(check[i]==false)
                list.add(i);
        }
        return list;
    }
}
//n TC
//smarter and better one
