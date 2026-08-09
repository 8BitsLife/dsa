/*
 * 88. Merge Sorted Array  [Easy]
 * https://leetcode.com/problems/merge-sorted-array/
 * Tags: Array, Two Pointers, Sorting
 * Runtime: 4 ms | Memory: 44.4 MB | Lang: java
 * Submitted: 2026-08-08  (id 2099579759)
 */
class Solution 
{
    public void merge(int[] nums1, int m, int[] nums2, int n) 
    {
        int i = m;

        for(int j = 0; j < n; j++)
        {
            nums1[i] = nums2[j];
            i++;
        }

        Arrays.sort(nums1);
    }
}
//Not the best case- next trying two pointer or something
//2nd submit- a more cleaner solution lol
//sorry leetcode, the cleaner one was bad as it consumed 4ms, going to original but this time for loop what am i doingggggggg
