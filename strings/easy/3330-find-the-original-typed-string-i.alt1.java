/*
 * 3330. Find the Original Typed String I  [Easy]
 * https://leetcode.com/problems/find-the-original-typed-string-i/
 * Tags: String
 * Runtime: 3 ms | Memory: 43.9 MB | Lang: java
 * Submitted: 2025-08-17  (id 1738675010)  [earlier version kept for comparison]
 */
class Solution 
{
    public int possibleStringCount(String word) 
    {
        int l=word.length();
        int unique=0;
        while(!word.isEmpty())
        {
            String ch=word.substring(0,1);
            {
                word=uniq(word);
                unique++;
            }
        }
        return l-unique+1;
    }
    String uniq(String str)
    {
        StringBuilder sb=new StringBuilder(str);
        sb.append(" ");
        for(int i=0;i<sb.length()-1;i++)
        {
            if(sb.charAt(i)==sb.charAt(i+1))
            continue;
            else
            {
                String st=sb.substring(i+1);
                return st.trim();
            }
        }
        return str;
    }//a complex code to an easy problem
}
