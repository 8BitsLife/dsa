/*
 * 3582. Generate Tag for Video Caption  [Easy]
 * https://leetcode.com/problems/generate-tag-for-video-caption/
 * Tags: String, Simulation
 * Runtime: 5 ms | Memory: 45.1 MB | Lang: java
 * Submitted: 2025-07-20  (id 1705008328)
 */
class Solution 
{
    public String generateTag(String caption) 
    {
        caption=caption.trim();
        caption=caption.toLowerCase();
        String str[]=caption.split(" ");
        for(int i=1;i<str.length;i++)
        {
            if(!(str[i].equals("")))
            str[i]=str[i].substring(0,1).toUpperCase()+str[i].substring(1);
        }
        String newstr="#";
        for(int i=0;i<str.length;i++)
        {
            newstr=newstr+str[i];
        }

        if(newstr.length()>100)
        newstr=newstr.substring(0,100);

        return newstr;
    }
}
