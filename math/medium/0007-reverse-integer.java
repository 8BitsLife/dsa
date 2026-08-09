/*
 * 7. Reverse Integer  [Medium]
 * https://leetcode.com/problems/reverse-integer/
 * Tags: Math
 * Runtime: 1 ms | Memory: 40.7 MB | Lang: java
 * Submitted: 2025-08-10  (id 1730523691)
 */
class Solution 
{
    public int reverse(int x) 
    {
        int sum=0;
        int neg=1;
        if(x*-1>0)
        {
            neg=-1;
            x=x*-1;
        }
        for(int i=x;i>0;i=i/10)
        {
            int d=i%10;
            if(sum>(Integer.MAX_VALUE-d)/10)
            return 0;
            sum=sum*10+d;
        }
        return neg*sum;

    }
}
