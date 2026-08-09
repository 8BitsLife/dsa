/*
 * 202. Happy Number  [Easy]
 * https://leetcode.com/problems/happy-number/
 * Tags: Hash Table, Math, Two Pointers, Floyd's Cycle Finding Algorithm
 * Runtime: 0 ms | Memory: 40.4 MB | Lang: java
 * Submitted: 2025-08-10  (id 1730549794)
 */
class Solution 
{
    public boolean isHappy(int n) 
    {
        int num=n;
        int sum=0;
        while(num>6)
        {
            for(int i=num;i>0;i=i/10)
            {
                sum=sum+(i%10)*(i%10);
            }
            if(sum==n)
            return false;
            num=sum;
            sum=0;
        }
        if(num==1)
        return true;
        else
        return false;
    }
}
