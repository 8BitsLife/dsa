/*
 * 2785. Sort Vowels in a String  [Medium]
 * https://leetcode.com/problems/sort-vowels-in-a-string/
 * Tags: String, Sorting
 * Runtime: 96 ms | Memory: 57.8 MB | Lang: java
 * Submitted: 2025-09-12  (id 1768561117)
 */
class Solution 
{
    public String sortVowels(String s) 
    {
        StringBuilder sb=new StringBuilder();
        char ch;
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            if("aeiouAEIOU".indexOf(ch)>=0)
            sb.append(ch).append(" ");
        }
        String vow[]=sb.toString().trim().split(" ");
        String temp;
        Arrays.sort(vow);
        int k=0;
        sb.setLength(0);
        for(int i=0;i<s.length();i++)
        {
            ch=s.charAt(i);
            if("aeiouAEIOU".indexOf(ch)>=0)
            sb.append(vow[k++]);
            else
            sb.append(ch);
        }
        return sb.toString();
    }
}
