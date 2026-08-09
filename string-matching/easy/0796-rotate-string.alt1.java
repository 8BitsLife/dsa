/*
 * 796. Rotate String  [Easy]
 * https://leetcode.com/problems/rotate-string/
 * Tags: String, String Matching
 * Runtime: 5 ms | Memory: 42.1 MB | Lang: java
 * Submitted: 2025-07-18  (id 1702796941)  [earlier version kept for comparison]
 */
class Solution 
{
    public boolean rotateString(String s, String goal) 
    {
        if(s.equals(goal))
        return true;
        String str="";

        for(int i=1;i<s.length();i++)
        {
            str=s.substring(1)+s.charAt(0);
            if(str.equals(goal))
            return true;
            s=str;
        }
        return false;
    }
}
//Brute Force
