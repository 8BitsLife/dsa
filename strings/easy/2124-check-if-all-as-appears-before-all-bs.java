/*
 * 2124. Check if All A's Appears Before All B's  [Easy]
 * https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/
 * Tags: String
 * Runtime: 0 ms | Memory: 41.8 MB | Lang: java
 * Submitted: 2025-07-19  (id 1703459768)
 */
class Solution 
{
    public boolean checkString(String s) 
    {
        if(s.contains("ba"))
        return false;
        else
        return true;
    }
}
//by use of lib methods
