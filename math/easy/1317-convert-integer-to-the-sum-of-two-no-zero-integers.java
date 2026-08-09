/*
 * 1317. Convert Integer to the Sum of Two No-Zero Integers  [Easy]
 * https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/
 * Tags: Math
 * Runtime: 0 ms | Memory: 41.3 MB | Lang: java
 * Submitted: 2025-09-11  (id 1767284257)
 */
class Solution 
{
    public int[] getNoZeroIntegers(int n) 
    {
        int arr[]=new int[2];
        outer:
        for(int i=1;i<=n;i++)
        {
            for(int j=i;j>0;j/=10)
            {
                if(j%10==0)
                continue outer;
            }
            for(int j=n-i;j>0;j/=10)
            {
                if(j%10==0)
                continue outer;
            }
            arr[0]=i;
            arr[1]=n-i;
            break;
        }
        return arr;
    }
}
