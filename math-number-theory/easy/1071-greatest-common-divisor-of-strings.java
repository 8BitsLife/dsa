/*
 * 1071. Greatest Common Divisor of Strings  [Easy]
 * https://leetcode.com/problems/greatest-common-divisor-of-strings/
 * Tags: Math, String, Euclidean Algorithm, Greatest Common Divisor
 * Runtime: 9 ms | Memory: 44.8 MB | Lang: java
 * Submitted: 2025-08-04  (id 1723328273)
 */
class Solution 
{
    public String gcdOfStrings(String str1, String str2) 
    {
        if (!(str1 + str2).equals(str2 + str1))
        return "";
        while(!str1.equals(str2))
        {
            if(str1.length()>str2.length())
            {
                if(str1.contains(str2))
                str1=str1.replaceFirst(str2,"");
            }
            else
            {
                if(str2.contains(str1))
                str2=str2.replaceFirst(str1,"");
            }
        }
        return str1;
    }
}
