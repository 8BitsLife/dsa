/*
 * 2180. Count Integers With Even Digit Sum  [Easy]
 * https://leetcode.com/problems/count-integers-with-even-digit-sum/
 * Tags: Math, Simulation
 * Runtime: 1 ms | Memory: 40.6 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737350095)
 */
class Solution 
{
    public int countEven(int num) 
    {
        int c=0;
        for(int i=1;i<=num;i++)
        {
            if(digsum(i)%2==0)
            c++;
        }
        return c;
    }
    int digsum(int n)
    {
        int sum=0;
        for(int i=n;i>0;i=i/10)
        sum=sum+i%10;
        return sum;
    }

}
