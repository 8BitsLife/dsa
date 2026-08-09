/*
 * 387. First Unique Character in a String  [Easy]
 * https://leetcode.com/problems/first-unique-character-in-a-string/
 * Tags: Hash Table, String, Queue, Counting
 * Runtime: 1867 ms | Memory: 47.1 MB | Lang: java
 * Submitted: 2025-08-03  (id 1722170801)
 */
class Solution 
{
    public int firstUniqChar(String s) 
    {
        char ch;
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            if(!(s.substring(0,i)+s.substring(i+1)).contains(ch+""))
            return i;
        }
        return -1;
    }
}
