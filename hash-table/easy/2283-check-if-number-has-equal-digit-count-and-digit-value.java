/*
 * 2283. Check if Number Has Equal Digit Count and Digit Value  [Easy]
 * https://leetcode.com/problems/check-if-number-has-equal-digit-count-and-digit-value/
 * Tags: Hash Table, String, Counting
 * Runtime: 8 ms | Memory: 42.7 MB | Lang: java
 * Submitted: 2025-07-19  (id 1703919534)
 */
import java.util.Scanner;
class Solution 
{
    public boolean digitCount(String num) 
    {
        String newnum="";
        for(int i=0;i<num.length();i++)
        {
            newnum=newnum+num.charAt(i)+" ";
        }
        String ch[]=newnum.split(" ");
        
        for(int i=0;i<ch.length;i++)
        {
            int count=0;
            for(int j=0;j<ch.length;j++)
            {
                if(String.valueOf(i).equals(ch[j]))
                count++;
            }
            if(!(String.valueOf(count).equals(ch[i])))
            return false;
        }
        return true;
    }
}
