/*
 * 2129. Capitalize the Title  [Easy]
 * https://leetcode.com/problems/capitalize-the-title/
 * Tags: String
 * Runtime: 13 ms | Memory: 43.3 MB | Lang: java
 * Submitted: 2025-07-19  (id 1703474990)  [earlier version kept for comparison]
 */
class Solution 
{
    public String capitalizeTitle(String title) 
    {
        title=title.toLowerCase();
        String a[]=title.split(" ");
        String newstr="";
        for(int i=0;i<a.length;i++)
        {
            if(a[i].length()>2)
            newstr=newstr+uppercase(a[i])+" ";
            else
            newstr=newstr+a[i]+" ";
        }
        return newstr.trim();
    }

    String uppercase(String str)
    {
        char ch=str.charAt(0);
        ch=Character.toUpperCase(ch);
        return (ch+str.substring(1));
    }
}
