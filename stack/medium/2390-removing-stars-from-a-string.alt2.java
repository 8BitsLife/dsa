/*
 * 2390. Removing Stars From a String  [Medium]
 * https://leetcode.com/problems/removing-stars-from-a-string/
 * Tags: String, Stack, Simulation
 * Runtime: 519 ms | Memory: 52.1 MB | Lang: java
 * Submitted: 2026-07-14  (id 2066717931)  [earlier version kept for comparison]
 */
class Solution 
{
    public String removeStars(String s) 
    {
        Stack<Character> ans=new Stack<>();

        for(int i=0; i<s.length(); i++)
        {
            char ch=s.charAt(i);
            if(ch!='*')
                ans.push(ch);
            else
                ans.pop();
        }
        String str="";

        while(!ans.isEmpty())
        {
            str=ans.pop()+str;
        }
        return str;
    }
}
//the most basic one O(n) TC and O(n) SC
