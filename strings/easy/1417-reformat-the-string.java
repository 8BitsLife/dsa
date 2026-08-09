/*
 * 1417. Reformat The String  [Easy]
 * https://leetcode.com/problems/reformat-the-string/
 * Tags: String
 * Runtime: 6 ms | Memory: 43.2 MB | Lang: java
 * Submitted: 2025-07-27  (id 1713299604)
 */
class Solution 
{
    public String reformat(String s) 
    {
        StringBuilder alp=new StringBuilder();
        StringBuilder dig=new StringBuilder();
        StringBuilder reform=new StringBuilder();
        char ch=0;
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            if(Character.isDigit(ch))
            dig.append(ch);
            else
            alp.append(ch); 
        }
        int diff=dig.length()-alp.length();

        if(diff==0||diff==-1||diff==1)
        {
            if(dig.length()>alp.length())
            {
                int i=0;
                for(i=0;i<alp.length();i++)
                {
                    reform.append(dig.charAt(i)).append(alp.charAt(i));
                }
                reform.append(dig.charAt(i));
                return reform.toString();
            }
            else if(dig.length()<alp.length())
            {
                int i=0;
                for(i=0;i<dig.length();i++)
                {
                    reform.append(alp.charAt(i)).append(dig.charAt(i));
                }
                reform.append(alp.charAt(i));
                return reform.toString();
            }
            else
            {
                int i=0;
                for(i=0;i<alp.length();i++)
                {
                    reform.append(dig.charAt(i)).append(alp.charAt(i));
                }
                return reform.toString();
            }
        }
        else
        return "";
    }
}
