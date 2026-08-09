/*
 * 1528. Shuffle String  [Easy]
 * https://leetcode.com/problems/shuffle-string/
 * Tags: Array, String
 * Runtime: 1 ms | Memory: 44.6 MB | Lang: java
 * Submitted: 2025-07-27  (id 1713549436)
 */
class Solution 
{
    public String restoreString(String s, int[] indices) 
    {
        StringBuilder str=new StringBuilder(s);
        for(int i=0;i<indices.length;i++)
        str.setCharAt(indices[i],s.charAt(i));
        
        return str.toString();
    }
}
