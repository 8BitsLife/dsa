/*
 * 5. Longest Palindromic Substring  [Medium]
 * https://leetcode.com/problems/longest-palindromic-substring/
 * Tags: Two Pointers, String, Dynamic Programming, Manacher
 * Runtime: 24 ms | Memory: 47 MB | Lang: java
 * Submitted: 2026-03-08  (id 1942259738)
 */
class Solution 
{
    public String longestPalindrome(String s) 
    {
        if(s.length()<=1)
            return s;
        
        StringBuilder lps=new StringBuilder("");
        StringBuilder palin=new StringBuilder("");
        int high,low;
        
        for(int i=1;i<s.length();i++)
        {
            low=i;
            high=i;
            //odd palindromes
            while(s.charAt(low)==s.charAt(high))
            {
                low--;
                high++;

                if(low==-1||high==s.length())
                    break;
            }
            //palin=s.substring(low+1,high);
            palin.append(s.substring(low+1,high));
            if(palin.length()>lps.length())
            {
                lps.setLength(0);
                lps.append(palin);
                palin.setLength(0);
            }
            palin.setLength(0);

            //even palindromes
            low=i-1;
            high=i;

            while(s.charAt(low)==s.charAt(high))
            {
                low--;
                high++;

                if(low==-1||high==s.length())
                    break;
            }
            //palin=s.substring(low+1,high);
            palin.append(s.substring(low+1,high));
            if(palin.length()>lps.length())
            {
                lps.setLength(0);
                lps.append(palin);
                palin.setLength(0);
            }
            palin.setLength(0);
        }
        return lps.toString();
    }
}
