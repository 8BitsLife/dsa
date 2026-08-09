/*
 * 2828. Check if a String Is an Acronym of Words  [Easy]
 * https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/
 * Tags: Array, String
 * Runtime: 1 ms | Memory: 44.4 MB | Lang: java
 * Submitted: 2025-08-17  (id 1738694425)
 */
class Solution 
{
    public boolean isAcronym(List<String> words, String s) 
    {
        if(words.size()!=s.length())
        return false;
        for(int i=0;i<s.length();i++)
        {
            if(words.get(i).charAt(0)!=s.charAt(i))
            return false;
        }
        return true;
    }
}
