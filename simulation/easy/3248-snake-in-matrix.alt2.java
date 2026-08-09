/*
 * 3248. Snake in Matrix  [Easy]
 * https://leetcode.com/problems/snake-in-matrix/
 * Tags: Array, String, Simulation
 * Runtime: 6 ms | Memory: 44.4 MB | Lang: java
 * Submitted: 2025-07-21  (id 1706140167)  [earlier version kept for comparison]
 */
class Solution 
{
    public int finalPositionOfSnake(int n, List<String> commands) 
    {
        int posL=0;
        int posR=0;

        while(commands.contains("UP")&&commands.contains("DOWN"))
        {
            commands.remove("UP");
            commands.remove("DOWN");
        }
        while(commands.contains("LEFT")&&commands.contains("RIGHT"))
        {
            commands.remove("LEFT");
            commands.remove("RIGHT");
        }


        for(int i=0;i<commands.size();i++)
        {
            if(commands.get(i).equals("UP"))
            posL-=1;
            if(commands.get(i).equals("DOWN"))
            posL+=1;
            if(commands.get(i).equals("RIGHT"))
            posR+=1;
            if(commands.get(i).equals("LEFT"))
            posR-=1;
        }
        return (posL*n)+posR;
    }
}
