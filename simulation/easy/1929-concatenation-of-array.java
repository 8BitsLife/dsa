/*
 * 1929. Concatenation of Array  [Easy]
 * https://leetcode.com/problems/concatenation-of-array/
 * Tags: Array, Simulation
 * Runtime: 1 ms | Memory: 45.3 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737067521)
 */
class Solution 
{
    public int[] getConcatenation(int[] nums) 
    {
        int ans[]=new int[2*nums.length];
        int l=nums.length;
        for(int i=0;i<ans.length;i++)
        {
            if(i<l)
            ans[i]=nums[i];
            else
            ans[i]=nums[i-l];
        }
        return ans;
    }
}
