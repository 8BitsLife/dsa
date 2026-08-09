/*
 * 15. 3Sum  [Medium]
 * https://leetcode.com/problems/3sum/
 * Tags: Array, Two Pointers, Sorting
 * Runtime: 1613 ms | Memory: 56 MB | Lang: java
 * Submitted: 2026-07-08  (id 2060847568)  [earlier version kept for comparison]
 */
class Solution 
{
    public List<List<Integer>> threeSum(int[] nums) 
    {
        int n=nums.length;
        Set<List<Integer>> set=new HashSet<>();

        for(int i=0;i<n;i++)
        {
            Set<Integer> hashSet=new HashSet<>();
            for(int j=i+1;j<n;j++)
            {
                int third=-(nums[i]+nums[j]);
                if(hashSet.contains(third))
                {
                    List<Integer> list=new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(third);
                    Collections.sort(list);
                    set.add(list);
                }
                hashSet.add(nums[j]);
            }
        }
        return new ArrayList<>(set);
    }
}
//Better Solution for this-- O(N2) which is the best TC for this sol
//But still Space Complexity is O(N) which can be better with a two pointer approach i guess
//doing that approach next
