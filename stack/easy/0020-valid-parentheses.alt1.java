/*
 * 20. Valid Parentheses  [Easy]
 * https://leetcode.com/problems/valid-parentheses/
 * Tags: String, Stack, Bracket Sequences
 * Runtime: 4 ms | Memory: 43.3 MB | Lang: java
 * Submitted: 2026-07-15  (id 2067957763)  [earlier version kept for comparison]
 */
class Solution 
{
    public boolean isValid(String s) 
    {
        Stack<Character> ans=new Stack<>();
        for(char ch: s.toCharArray())
        {
            if(ch=='(' || ch=='[' || ch=='{')
                ans.push(ch);
            else
            {
                if(ans.isEmpty())
                    return false;
                char top=ans.pop();
                if(ch==')' && top!='(')
                    return false;
                if(ch==']' && top!='[')
                    return false;
                if(ch=='}' && top!='{')
                    return false;
            }
        }
        return ans.isEmpty(); //gives true if empty as it should if valid parentheses
    }
}
//simple stack solution
