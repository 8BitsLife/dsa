/*
 * 3216. Lexicographically Smallest String After a Swap  [Easy]
 * https://leetcode.com/problems/lexicographically-smallest-string-after-a-swap/
 * Tags: String, Greedy
 * Runtime: 3 ms | Memory: 43 MB | Lang: java
 * Submitted: 2025-07-21  (id 1706225561)
 */
class Solution 
{
    public String getSmallestString(String s) 
    {
        s=s+" ";
        int check=0;
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i+1)==' ')
            {
                str.append(s.charAt(i));
                break;
            }
            if((s.charAt(i)%2==s.charAt(i+1)%2)&&check==0&&(s.charAt(i)>s.charAt(i+1)))
            {
                str.append(s.charAt(i+1));
                str.append(s.charAt(i));
                i=i+1;
                check=1;
                if(s.charAt(i+1)==' ')
                {
                    break;
                }
            }
            else
            str.append(s.charAt(i));
        }
        return str.toString();
    }
}
