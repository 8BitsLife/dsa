/*
 * 796. Rotate String  [Easy]
 * https://leetcode.com/problems/rotate-string/
 * Tags: String, String Matching
 * Runtime: 0 ms | Memory: 41.2 MB | Lang: java
 * Submitted: 2025-07-18  (id 1702799737)
 */
class Solution 
{
    public boolean rotateString(String s, String goal) 
    {
        if(s.length()!=goal.length())
        return false;
        if((s+s).contains(goal))
        return true;
        else
        return false;
    }

}
//Optimal Approach using .contains()
