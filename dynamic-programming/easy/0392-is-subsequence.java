/*
 * 392. Is Subsequence  [Easy]
 * https://leetcode.com/problems/is-subsequence/
 * Tags: Two Pointers, String, Dynamic Programming
 * Runtime: 0 ms | Memory: 41.8 MB | Lang: java
 * Submitted: 2025-07-25  (id 1711283567)
 */
class Solution 
{
    public boolean isSubsequence(String s, String t) 
    {
        char ch;
        for(int i=0;i<s.length();i++)
        {
            if(t.indexOf(s.charAt(i))==-1)
            return false;
            else
            t=t.substring(t.indexOf(s.charAt(i))+1);
        }
        return true;
    }
}
//personalized_solution that beats 100%
