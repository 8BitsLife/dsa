/*
 * 345. Reverse Vowels of a String  [Easy]
 * https://leetcode.com/problems/reverse-vowels-of-a-string/
 * Tags: Two Pointers, String
 * Runtime: 17 ms | Memory: 45.9 MB | Lang: java
 * Submitted: 2025-07-25  (id 1711102512)
 */
class Solution 
{
    public String reverseVowels(String s) 
    {
        StringBuilder str=new StringBuilder();
        StringBuilder vow=new StringBuilder();
        StringBuilder strnew=new StringBuilder();
        String ch="";
        for(int i=0;i<s.length();i++)
        {
            ch=s.substring(i,i+1);
            if(ch.equalsIgnoreCase("a")||ch.equalsIgnoreCase("e")||ch.equalsIgnoreCase("i")||ch.equalsIgnoreCase("o")||ch.equalsIgnoreCase("u"))
            {
                vow.append(ch);
                str.append("_");
            }
            else
            str.append(ch);
        }
        int c=vow.length()-1;
        for(int i=0;i<s.length();i++)
        {
            ch=str.substring(i,i+1);
            if(ch.equals("_"))
            strnew.append(vow.charAt(c--));
            else
            strnew.append(ch);
        }

        return strnew.toString();
    }
}
