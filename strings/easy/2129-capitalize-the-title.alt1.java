/*
 * 2129. Capitalize the Title  [Easy]
 * https://leetcode.com/problems/capitalize-the-title/
 * Tags: String
 * Runtime: 10 ms | Memory: 43.8 MB | Lang: java
 * Submitted: 2025-07-19  (id 1703477060)  [earlier version kept for comparison]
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
        return (Character.toUpperCase(str.charAt(0))+str.substring(1));
    }
}
