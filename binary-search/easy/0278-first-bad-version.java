/*
 * 278. First Bad Version  [Easy]
 * https://leetcode.com/problems/first-bad-version/
 * Tags: Binary Search, Interactive
 * Runtime: 24 ms | Memory: 40.2 MB | Lang: java
 * Submitted: 2025-08-15  (id 1736171418)
 */
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl 
{
    public int firstBadVersion(int n) 
    {
        int mid,start=1,end=n;

        while(start<end)
        {
            mid=start+(end-start)/2;//to avoid more time complexity
            if(isBadVersion(mid))
            end=mid;
            else
            start=mid+1;
        }
        return start;
    }
}
