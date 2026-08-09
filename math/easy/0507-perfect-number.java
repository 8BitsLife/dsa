/*
 * 507. Perfect Number  [Easy]
 * https://leetcode.com/problems/perfect-number/
 * Tags: Math
 * Runtime: 2079 ms | Memory: 40.7 MB | Lang: java
 * Submitted: 2025-08-16  (id 1737317007)
 */
class Solution 
{
    public boolean checkPerfectNumber(int num) 
    {
        int sum=0;
        for(int i=1;i<=num/2;i++)
        if(num%i==0)
        sum=sum+i;
        if(sum==num)
        return true;
        else
        return false;
    }
}
