/*
 * 2810. Faulty Keyboard  [Easy]
 * https://leetcode.com/problems/faulty-keyboard/
 * Tags: String, Simulation
 * Runtime: 3 ms | Memory: 45.2 MB | Lang: java
 * Submitted: 2025-07-20  (id 1704848054)
 */
class Solution 
{
    public String finalString(String s) 
    {
        StringBuilder str= new StringBuilder();

        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='i')
            str.reverse();
            else
            str.append(s.charAt(i));
        }
        return str.toString();
    }
}
//Using StringBuilder
