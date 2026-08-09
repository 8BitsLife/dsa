/*
 * 5. Longest Palindromic Substring  [Medium]
 * https://leetcode.com/problems/longest-palindromic-substring/
 * Tags: Two Pointers, String, Dynamic Programming, Manacher
 * Runtime: 27 ms | Memory: 46.9 MB | Lang: java
 * Submitted: 2026-03-08  (id 1942252933)  [earlier version kept for comparison]
 */
class Solution 
{
    public String longestPalindrome(String s) 
    {
        if(s.length()<=1)
            return s;
        
        String lps="",palin="";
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
            palin=s.substring(low+1,high);
            if(palin.length()>lps.length())
            {
                lps=palin;
            }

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
            palin=s.substring(low+1,high);
            if(palin.length()>lps.length())
            {
                lps=palin;
            }
        }
        return lps;
    }
}
