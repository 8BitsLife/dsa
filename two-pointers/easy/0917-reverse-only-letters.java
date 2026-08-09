/*
 * 917. Reverse Only Letters  [Easy]
 * https://leetcode.com/problems/reverse-only-letters/
 * Tags: Two Pointers, String
 * Runtime: 1 ms | Memory: 41.4 MB | Lang: java
 * Submitted: 2025-08-01  (id 1719550007)
 */
class Solution 
{
    public String reverseOnlyLetters(String s) 
    {
        StringBuilder let=new StringBuilder();
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i++)
        if(Character.isLetter(s.charAt(i)))
        let.append(s.charAt(i));
        let=let.reverse();
        int j=0;
        for(int i=0;i<s.length();i++)
        {
            if(Character.isLetter(s.charAt(i)))
            str.append(let.charAt(j++));
            else
            str.append(s.charAt(i));
        }
        return str.toString();
    }
}
