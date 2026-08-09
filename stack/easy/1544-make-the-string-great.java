/*
 * 1544. Make The String Great  [Easy]
 * https://leetcode.com/problems/make-the-string-great/
 * Tags: String, Stack
 * Runtime: 14 ms | Memory: 45.2 MB | Lang: java
 * Submitted: 2025-07-27  (id 1713606972)
 */
class Solution 
{
    public String makeGood(String s) 
    {
        StringBuilder str=new StringBuilder();
        int check=0;
        while(true)
        {
            for(char ch='a';ch<='z';ch++)
            {
                str.setLength(0);
                str.append(ch).append(Character.toUpperCase(ch));
                if(s.contains(str))
                {
                    s=s.replace(str,"");
                    check=1;
                    break;
                }
                str=str.reverse();
                if(s.contains(str))
                {
                    s=s.replace(str,"");
                    check=1;
                    break;
                }
                check=0;
            }
            if(check==0)
            break;
        }
        return s;
    }
}
