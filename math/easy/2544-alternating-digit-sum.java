/*
 * 2544. Alternating Digit Sum  [Easy]
 * https://leetcode.com/problems/alternating-digit-sum/
 * Tags: Math
 * Runtime: 0 ms | Memory: 40.9 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737480873)
 */
class Solution 
{
    public int alternateDigitSum(int n) 
    {
        int rev=0;
        for(int i=n;i>0;i=i/10)
        {
            rev=rev*10+i%10;
        }
        n=rev;
        int c=2;
        int sum=0;
        for(int i=n;i>0;i=i/10)
        {
            if(c%2==0)
            sum=sum+i%10;
            else
            sum=sum-i%10;
            c++;
        }
        return sum;
    }
}
