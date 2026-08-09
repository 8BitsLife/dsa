/*
 * 2390. Removing Stars From a String  [Medium]
 * https://leetcode.com/problems/removing-stars-from-a-string/
 * Tags: String, Stack, Simulation
 * Runtime: 434 ms | Memory: 48.5 MB | Lang: java
 * Submitted: 2026-07-14  (id 2066719497)  [earlier version kept for comparison]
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
        StringBuilder sb= new StringBuilder();

        while(!ans.isEmpty())
        {
            sb.insert(0, ans.pop());
        }
        return sb.toString();
    }
}
//1st submit-- the most basic one O(n) TC and O(n) SC
//2nd submit-- optimized to stringbuilder
