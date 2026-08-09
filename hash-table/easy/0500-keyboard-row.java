/*
 * 500. Keyboard Row  [Easy]
 * https://leetcode.com/problems/keyboard-row/
 * Tags: Array, Hash Table, String
 * Runtime: 0 ms | Memory: 41.8 MB | Lang: java
 * Submitted: 2025-08-17  (id 1738624881)
 */
class Solution 
{
    public String[] findWords(String[] words) 
    {
        String str="";
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.length;i++)
        {
            str=words[i];
            str=str.toLowerCase();
            if("qwertyuiop".contains(str.substring(0,1)))
            {
                boolean check=true;
                for(int j=1;j<str.length();j++)
                {
                    String ch=str.substring(j,j+1);
                    if("qwertyuiop".contains(ch))
                    check=true;
                    else
                    {
                        check=false;
                        break;
                    }
                }
                if(check)
                sb.append(words[i]).append(" ");
            }
            else if("asdfghjkl".contains(str.substring(0,1)))
            {
                boolean check=true;
                for(int j=1;j<str.length();j++)
                {
                    String ch=str.substring(j,j+1);
                    if("asdfghjkl".contains(ch))
                    check=true;
                    else
                    {
                        check=false;
                        break;
                    }
                }
                if(check)
                sb.append(words[i]).append(" ");
            }
            else
            {
                boolean check=true;
                for(int j=1;j<str.length();j++)
                {
                    String ch=str.substring(j,j+1);
                    if("zxcvbnm".contains(ch))
                    check=true;
                    else
                    {
                        check=false;
                        break;
                    }
                }
                if(check)
                sb.append(words[i]).append(" ");
            }
        }
        str=sb.toString().trim();
        if(str.isEmpty())
        {
            return new String[0];
        }
        return str.split(" ");
    }
}
