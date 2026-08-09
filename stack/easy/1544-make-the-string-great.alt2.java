/*
 * 1544. Make The String Great  [Easy]
 * https://leetcode.com/problems/make-the-string-great/
 * Tags: String, Stack
 * Runtime: 21 ms | Memory: 45.5 MB | Lang: java
 * Submitted: 2025-07-27  (id 1713586102)  [earlier version kept for comparison]
 */
class Solution 
{
    public String makeGood(String s) 
    {
        int check=0;
        while(true)
        {
            for(char ch='a';ch<='z';ch++)
            {
                if(s.contains(ch+""+Character.toUpperCase(ch)))
                {
                    s=s.replace(ch+""+Character.toUpperCase(ch),"");
                    check=1;
                    break;
                }
                if(s.contains(Character.toUpperCase(ch)+""+ch))
                {
                    s=s.replace(Character.toUpperCase(ch)+""+ch,"");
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
