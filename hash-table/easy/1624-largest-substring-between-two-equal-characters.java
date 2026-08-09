/*
 * 1624. Largest Substring Between Two Equal Characters  [Easy]
 * https://leetcode.com/problems/largest-substring-between-two-equal-characters/
 * Tags: Hash Table, String
 * Runtime: 1 ms | Memory: 41.3 MB | Lang: java
 * Submitted: 2025-07-30  (id 1717479174)
 */
class Solution 
{
    public int maxLengthBetweenEqualCharacters(String s) 
    {
        char ch;
        int in;
        int max=-1;
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            in=s.lastIndexOf(ch);
            if(i!=in&&i!=-1)
            max=Math.max(max,in-i-1);
        }
        return max;
    }
}
