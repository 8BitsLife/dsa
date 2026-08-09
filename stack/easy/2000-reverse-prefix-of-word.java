/*
 * 2000. Reverse Prefix of Word  [Easy]
 * https://leetcode.com/problems/reverse-prefix-of-word/
 * Tags: Two Pointers, String, Stack
 * Runtime: 0 ms | Memory: 41.5 MB | Lang: java
 * Submitted: 2025-08-01  (id 1719635645)
 */
class Solution 
{
    public String reversePrefix(String word, char ch) 
    {
        if(word.indexOf(ch)==-1)
        return word;
        StringBuilder str= new StringBuilder();
        str.append(word.substring(0,word.indexOf(ch)+1));
        str=str.reverse();
        str.append(word.substring(word.indexOf(ch)+1));
        return str.toString();
    }
}
