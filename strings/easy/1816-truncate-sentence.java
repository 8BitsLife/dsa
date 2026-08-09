/*
 * 1816. Truncate Sentence  [Easy]
 * https://leetcode.com/problems/truncate-sentence/
 * Tags: Array, String
 * Runtime: 1 ms | Memory: 42.5 MB | Lang: java
 * Submitted: 2025-08-01  (id 1719790152)
 */
class Solution 
{
    public String truncateSentence(String s, int k) 
    {
        StringBuilder str=new StringBuilder();
        String a[]=s.split(" ");
        for(int i=0;i<k;i++)
        {
            str.append(a[i]).append(" ");
        }
        s="";
        s=str.toString().trim();
        return s;
    }
}
