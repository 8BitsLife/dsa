/*
 * 1592. Rearrange Spaces Between Words  [Easy]
 * https://leetcode.com/problems/rearrange-spaces-between-words/
 * Tags: String
 * Runtime: 3 ms | Memory: 41.8 MB | Lang: java
 * Submitted: 2025-07-28  (id 1714930787)
 */
class Solution 
{
    public String reorderSpaces(String text) 
    {
        if(text.length()==1)
        return text;
        int ans=0;
        int mod=0;
        int count=0;
        int k=0;
        for(int i=0;i<text.length();i++)
        {
            if(text.charAt(i)==' ')
            {
                count++;
                k=i;
            }
        }
        String textnew=text.trim();
        String a[]=textnew.split("\\s+");
        
        if(a.length-1==0)
        mod=count;
        else
        {
            mod=count%(a.length-1);
            ans=count/(a.length-1);
        }
        StringBuilder btw=new StringBuilder();
        StringBuilder end=new StringBuilder();
        StringBuilder newstr=new StringBuilder();
        for(int i=0;i<ans;i++)
        btw.append(" ");
        for(int i=0;i<mod;i++)
        end.append(" ");
        for(int i=0;i<a.length;i++)
        {
            newstr.append(a[i]).append(btw);
        }
        btw.setLength(0);
        btw.append(newstr.toString().trim());
        btw.append(end);
        return btw.toString();
    }
}
