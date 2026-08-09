/*
 * 415. Add Strings  [Easy]
 * https://leetcode.com/problems/add-strings/
 * Tags: Math, String, Simulation
 * Runtime: 7 ms | Memory: 45 MB | Lang: java
 * Submitted: 2025-07-26  (id 1712253087)
 */
import java.util.Scanner;
class Solution 
{
    public String addStrings(String num1, String num2) 
    {
        StringBuilder sum=new StringBuilder();
        StringBuilder n1=new StringBuilder();
        StringBuilder n2=new StringBuilder();
        if(num1.length()>num2.length())
        {
            n1.append(num1);
            n2.append(num2);
        }
        else
        {
            n1.append(num2);
            n2.append(num1);
        }
        int l1=n1.length();
        int l2=n2.length();

        for(int i=0;i<(l1-l2);i++)
        n2.insert(0,"0");
        int dsum=0;
        int carry=0;
        for(int i=n1.length()-1;i>=0;i--)
        {
            int nu1=Integer.parseInt(n1.charAt(i)+"");
            int nu2=Integer.parseInt(n2.charAt(i)+"");
            dsum=nu1+nu2+carry;
            if(dsum>9)
            {
                carry=1;
                sum.insert(0,dsum%10);
            }
            else
            {
                carry=0;
                sum.insert(0,dsum);
            }
        }
        if(carry==1)
        sum.insert(0,carry);
        return sum.toString();        
    }
}
