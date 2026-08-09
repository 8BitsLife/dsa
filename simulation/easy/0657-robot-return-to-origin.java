/*
 * 657. Robot Return to Origin  [Easy]
 * https://leetcode.com/problems/robot-return-to-origin/
 * Tags: String, Simulation
 * Runtime: 6 ms | Memory: 44.6 MB | Lang: java
 * Submitted: 2025-08-03  (id 1722184222)
 */
class Solution 
{
    public boolean judgeCircle(String moves) 
    {
        int countY=0;
        int countX=0;
        char ch;
        for(int i=0;i<moves.length();i++)
        {
            ch=moves.charAt(i);
            if(ch=='U')
            countY++;
            else if(ch=='D')
            countY--;
            else if(ch=='L')
            countX++;
            else
            countX--;
        }
        if(countY==0&&countX==0)
        return true;
        else 
        return false;
    }
}
