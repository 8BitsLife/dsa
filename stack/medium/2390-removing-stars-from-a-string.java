/*
 * 2390. Removing Stars From a String  [Medium]
 * https://leetcode.com/problems/removing-stars-from-a-string/
 * Tags: String, Stack, Simulation
 * Runtime: 30 ms | Memory: 48.1 MB | Lang: java
 * Submitted: 2026-07-14  (id 2066723590)
 */
class Solution 
{
    public String removeStars(String s) 
    {
        StringBuilder sb=new StringBuilder();
        for(int i=0; i<s.length(); i++)
        {
            char ch= s.charAt(i);
            if(ch=='*')
            {
                sb.deleteCharAt(sb.length()-1);
            }
            else
            {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
//1st submit-- the most basic one O(n) TC and O(n) SC
//2nd submit-- optimized to stringbuilder
//3rd submit-- replaced stack to stringbuilder now
