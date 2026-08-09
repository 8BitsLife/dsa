/*
 * 434. Number of Segments in a String  [Easy]
 * https://leetcode.com/problems/number-of-segments-in-a-string/
 * Tags: String
 * Runtime: 1 ms | Memory: 41.2 MB | Lang: java
 * Submitted: 2025-07-31  (id 1718586573)
 */
class Solution 
{
    public int countSegments(String s) 
    {
        s=s.trim();
        if(s.equals(""))
        return 0;
        return s.split("\\s+").length;
    }
}
