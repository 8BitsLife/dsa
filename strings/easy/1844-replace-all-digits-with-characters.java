/*
 * 1844. Replace All Digits with Characters  [Easy]
 * https://leetcode.com/problems/replace-all-digits-with-characters/
 * Tags: String
 * Runtime: 1 ms | Memory: 41.7 MB | Lang: java
 * Submitted: 2025-08-01  (id 1719812707)
 */
class Solution 
{
    public String replaceDigits(String s) 
    {
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length()/2*2;i+=2)
        {
            str.append(s.charAt(i)).append((char)(s.charAt(i)+Integer.parseInt(s.substring(i+1,i+2))));
        }
        if(s.length()%2==1)
        str.append(s.charAt(s.length()-1));
        return str.toString();
    }
}
