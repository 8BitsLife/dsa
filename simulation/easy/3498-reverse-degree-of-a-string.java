/*
 * 3498. Reverse Degree of a String  [Easy]
 * https://leetcode.com/problems/reverse-degree-of-a-string/
 * Tags: String, Simulation
 * Runtime: 1 ms | Memory: 42.6 MB | Lang: java
 * Submitted: 2025-07-21  (id 1706046217)
 */
class Solution 
{
    public int reverseDegree(String s) 
    {
        int sum=0;
        for(int i=0;i<s.length();i++)
        {
            sum=sum+(123-s.charAt(i))*(i+1);
        }
        return sum;
    }
}
