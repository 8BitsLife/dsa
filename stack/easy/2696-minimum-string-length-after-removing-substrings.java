/*
 * 2696. Minimum String Length After Removing Substrings  [Easy]
 * https://leetcode.com/problems/minimum-string-length-after-removing-substrings/
 * Tags: String, Stack, Simulation
 * Runtime: 7 ms | Memory: 45 MB | Lang: java
 * Submitted: 2025-07-20  (id 1704784670)
 */
class Solution 
{
    public int minLength(String s) 
    {
        while(true)
        {
            if(s.contains("AB"))
            s=s.replace("AB","");
            else if(s.contains("CD"))
            s=s.replace("CD","");
            else
            return s.length();
        }
    }
}
