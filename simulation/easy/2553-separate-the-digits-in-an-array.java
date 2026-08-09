/*
 * 2553. Separate the Digits in an Array  [Easy]
 * https://leetcode.com/problems/separate-the-digits-in-an-array/
 * Tags: Array, Simulation
 * Runtime: 24 ms | Memory: 45.4 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737444936)
 */
class Solution 
{
    public int[] separateDigits(int[] nums) 
    {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<nums.length;i++)
        sb.append(nums[i]);

        String a[]=sb.toString().split("");
        int n[]=new int[a.length];
        for(int i=0;i<a.length;i++)
        n[i]=Integer.parseInt(a[i]);

        return n;
    }
}
