/*
 * 1945. Sum of Digits of String After Convert  [Easy]
 * https://leetcode.com/problems/sum-of-digits-of-string-after-convert/
 * Tags: String, Simulation
 * Runtime: 9 ms | Memory: 43.2 MB | Lang: java
 * Submitted: 2025-07-19  (id 1703443515)  [earlier version kept for comparison]
 */
class Solution 
{
    public int getLucky(String s, int k) 
    {
        char ch;
        String str="";
        int num;
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            num=(int)ch-96;
            str=str+num+"";
        }
        int sum=0;

        for(int i=0;i<k;i++)
        {
            for(int j=0;j<str.length();j++)
            {
                sum=sum+(int)str.charAt(j)-(int)'0';
            }
            str=String.valueOf(sum);
            sum=0;
        }
    
        return Integer.parseInt(str);
    }
}
//Do not parse before but parse after the sum calculation
