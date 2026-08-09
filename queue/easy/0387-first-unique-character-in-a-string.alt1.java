/*
 * 387. First Unique Character in a String  [Easy]
 * https://leetcode.com/problems/first-unique-character-in-a-string/
 * Tags: Hash Table, String, Queue, Counting
 * Runtime: 2501 ms | Memory: 47.4 MB | Lang: java
 * Submitted: 2025-08-03  (id 1722145775)  [earlier version kept for comparison]
 */
class Solution 
{
    public int firstUniqChar(String s) 
    {
        StringBuilder str=new StringBuilder();
        char ch;
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            str.append(s.substring(0,i));
            str.append(s.substring(i+1));
            if(!str.toString().contains(ch+""))
            return i;
            str.setLength(0);
        }
        return -1;
    }
}
