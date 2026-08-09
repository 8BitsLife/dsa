/*
 * 2396. Strictly Palindromic Number  [Medium]
 * https://leetcode.com/problems/strictly-palindromic-number/
 * Tags: Math, Two Pointers, Brainteaser
 * Runtime: 0 ms | Memory: 40.5 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737855549)
 */
class Solution 
{
    public boolean isStrictlyPalindromic(int n) 
    {
        String ptr="";
        for(int j=2;j<=n-2;j++)
        {
            ptr=giveBase(n,j);
            if(!isPalim(ptr))
            return false;
        }
        return true;
    }

    String giveBase(int n,int base)
    {
        StringBuilder str=new StringBuilder();
        while(n>0)
        {
            str.append(n%base);
            n=n/base;
        }
        return str.toString();
    }

    boolean isPalim(String s)
    {
        int start=0;
        int end=s.length()-1;
        while(end>start)
        {
            if(s.charAt(start++)!=s.charAt(end--))
            return false;
        }
        return true;
    }
}//fucking beauty
