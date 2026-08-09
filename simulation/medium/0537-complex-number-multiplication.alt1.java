/*
 * 537. Complex Number Multiplication  [Medium]
 * https://leetcode.com/problems/complex-number-multiplication/
 * Tags: Math, String, Simulation
 * Runtime: 4 ms | Memory: 48.4 MB | Lang: java
 * Submitted: 2026-06-28  (id 2048338264)  [earlier version kept for comparison]
 */
class Solution 
{
    public String complexNumberMultiply(String num1, String num2) 
    {
        int r1=0,r2=0,i1=0,i2=0;
        String temp="";

        for(char ch:num1.toCharArray())
        {
            if(ch=='+')
            {
                r1=Integer.parseInt(temp);
                temp="";
            }
            else if(ch=='i')
            {
                i1=Integer.parseInt(temp);
                temp="";
            }
            else
            {
                temp=temp+ch;
            }
        }

        temp="";

        for(char ch:num2.toCharArray())
        {
            if(ch=='+')
            {
                r2=Integer.parseInt(temp);
                temp="";
            }
            else if(ch=='i')
            {
                i2=Integer.parseInt(temp);
                temp="";
            }
            else
            {
                temp=temp+ch;
            }
        }
        temp="";

        temp=temp+Integer.toString((r1*r2)-(i1*i2))+"+";
        temp=temp+Integer.toString((r1*i2)+(i1*r2))+"i";

        return temp;
    }
}
