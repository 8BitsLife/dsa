/*
 * 3248. Snake in Matrix  [Easy]
 * https://leetcode.com/problems/snake-in-matrix/
 * Tags: Array, String, Simulation
 * Runtime: 2 ms | Memory: 44.4 MB | Lang: java
 * Submitted: 2025-07-21  (id 1706144377)
 */
class Solution 
{
    public int finalPositionOfSnake(int n, List<String> commands) 
    {
        int posL=0;
        int posR=0;
        for(int i=0;i<commands.size();i++)
        {
            if(commands.get(i).equals("UP"))
            posL--;
            else if(commands.get(i).equals("DOWN"))
            posL++;
            else if(commands.get(i).equals("RIGHT"))
            posR++;
            else
            posR--;
        }
        return (posL*n)+posR;
    }
}
