/*
 * 8. String to Integer (atoi)  [Medium]
 * https://leetcode.com/problems/string-to-integer-atoi/
 * Tags: String
 * Runtime: 1 ms | Memory: 43.7 MB | Lang: java
 * Submitted: 2026-06-28  (id 2048372037)
 */
class Solution 
{
    public int myAtoi(String s) 
    {
        long num=0;
        int i=0;
        int l=s.length();
        int min=Integer.MIN_VALUE;
        int max=Integer.MAX_VALUE;

        while(i<l && s.charAt(i)==' ')
        {
            i++;
        }

        if(i==l)
        return (int)num;

        int check=1;
        if(s.charAt(i)=='+')
        {
            check=1;
            i++;
        }
        else if(s.charAt(i)=='-')
        {
            check=-1;
            i++;
        }

        while(i<l && Character.isDigit(s.charAt(i)))
        {
            int digit=s.charAt(i)-'0';                //to get the real value using base ascii of inetgers,you get me lol
            num=num*10+digit;

            if(num*check<=min)
            return min;
            if(num*check>=max)
            return max;

            i++;
        }

        return (int)(check*num);
    }
}
