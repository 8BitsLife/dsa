/*
 * 2108. Find First Palindromic String in the Array  [Easy]
 * https://leetcode.com/problems/find-first-palindromic-string-in-the-array/
 * Tags: Array, Two Pointers, String
 * Runtime: 2 ms | Memory: 45.7 MB | Lang: java
 * Submitted: 2025-08-01  (id 1719733970)
 */
class Solution 
{
    public String firstPalindrome(String[] words) 
    {
        boolean check;
        int l;
        for(int i=0;i<words.length;i++)
        {
            check=true;
            l=words[i].length();
            for(int j=0;l>j;j++,l--)
            {
                if(words[i].charAt(j)!=words[i].charAt(l-1))
                {
                    check=false;
                    break;
                }
            }
            if(check)
            return words[i];
        }
        return "";
    }
}
