/*
 * 3099. Harshad Number  [Easy]
 * https://leetcode.com/problems/harshad-number/
 * Tags: Math
 * Runtime: 0 ms | Memory: 40.4 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737324356)
 */
class Solution 
{
    public int sumOfTheDigitsOfHarshadNumber(int x)
    {
        int sum=0;
        for(int i=x;i>0;i=i/10)//simplest solution
        sum=sum+i%10;
        if(x%sum==0)
        return sum;
        else
        return -1;
    }
}
