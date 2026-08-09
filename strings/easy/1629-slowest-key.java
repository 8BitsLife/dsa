/*
 * 1629. Slowest Key  [Easy]
 * https://leetcode.com/problems/slowest-key/
 * Tags: Array, String
 * Runtime: 1 ms | Memory: 44.6 MB | Lang: java
 * Submitted: 2025-07-31  (id 1718444045)
 */
class Solution 
{
    public char slowestKey(int[] releaseTimes, String keysPressed) 
    {
        int max=releaseTimes[0];
        char ch;
        char chmax=keysPressed.charAt(0);
        for(int i=1;i<keysPressed.length();i++)
        {
            ch=keysPressed.charAt(i);
            if(releaseTimes[i]-releaseTimes[i-1]>=max)
            {
                if(releaseTimes[i]-releaseTimes[i-1]==max&&ch>chmax)
                {
                    chmax=ch;
                    continue;
                }
                if(releaseTimes[i]-releaseTimes[i-1]>max)
                {
                    chmax=ch;
                }
                max=releaseTimes[i]-releaseTimes[i-1];
            }
        }
        return chmax;
    }
}
