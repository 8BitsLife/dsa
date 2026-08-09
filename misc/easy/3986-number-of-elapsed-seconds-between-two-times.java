/*
 * 3986. Number of Elapsed Seconds Between Two Times  [Easy]
 * https://leetcode.com/problems/number-of-elapsed-seconds-between-two-times/
 * Tags: 
 * Runtime: 1 ms | Memory: 44.2 MB | Lang: java
 * Submitted: 2026-07-16  (id 2070454631)
 */
class Solution 
{
    public int secondsBetweenTimes(String startTime, String endTime) 
    {
        int sum=0;

        int s1=Integer.parseInt(startTime.substring(6,8));
        int s2=Integer.parseInt(endTime.substring(6,8));

        int m1=Integer.parseInt(startTime.substring(3,5));
        int m2=Integer.parseInt(endTime.substring(3,5));

        int h1=Integer.parseInt(startTime.substring(0,2));
        int h2=Integer.parseInt(endTime.substring(0,2));
        sum=sum+h2*3600+m2*60+s2;
        sum=sum-(h1*3600+m1*60+s1);
        return sum;
    }
}
//either im dumb or leetcode is
