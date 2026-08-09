/*
 * 2309. Greatest English Letter in Upper and Lower Case  [Easy]
 * https://leetcode.com/problems/greatest-english-letter-in-upper-and-lower-case/
 * Tags: Hash Table, String, Enumeration
 * Runtime: 20 ms | Memory: 44.2 MB | Lang: java
 * Submitted: 2025-07-20  (id 1704736807)
 */
class Solution 
{
    public String greatestLetter(String s) 
    {
        int max=0;
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);           
            if(Character.isLetter(ch)&&Character.isLowerCase(ch)&&s.contains((char)(ch-32)+""))
            {
                if(max<(ch-32))
                {
                    max=ch-32;
                }
            }            
        }
        if(max==0)
        return "";
        
        return (char)max+"";
    }
}
