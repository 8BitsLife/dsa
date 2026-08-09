/*
 * 537. Complex Number Multiplication  [Medium]
 * https://leetcode.com/problems/complex-number-multiplication/
 * Tags: Math, String, Simulation
 * Runtime: 1 ms | Memory: 42.6 MB | Lang: java
 * Submitted: 2026-06-28  (id 2048340524)
 */
class Solution 
{
    public String complexNumberMultiply(String num1, String num2) 
    {
        int r1=0,r2=0,i1=0,i2=0;
        StringBuilder temp = new StringBuilder();

        for(char ch:num1.toCharArray())
        {
            if(ch=='+')
            {
                r1=Integer.parseInt(temp.toString());
                temp.setLength(0);
            }
            else if(ch=='i')
            {
                i1=Integer.parseInt(temp.toString());
                temp.setLength(0);
            }
            else
            {
                temp.append(ch);
            }
        }

        temp.setLength(0);

        for(char ch:num2.toCharArray())
        {
            if(ch=='+')
            {
                r2=Integer.parseInt(temp.toString());
                temp.setLength(0);
            }
            else if(ch=='i')
            {
                i2=Integer.parseInt(temp.toString());
                temp.setLength(0);
            }
            else
            {
                temp.append(ch);
            }
        }
        temp.setLength(0);

        temp.append((r1*r2)-(i1*i2));
        temp.append("+");
        temp.append((r1*i2)+(i1*r2));
        temp.append("i");

        return temp.toString();
    }
}

//String Approach beats 20% but StringBuilder beats 96%,,,, letssss gooooo
//Also no need to parse int to string in stringbuilder as it does it for me
