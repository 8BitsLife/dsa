/*
 * 18. 4Sum  [Medium]
 * https://leetcode.com/problems/4sum/
 * Tags: Array, Two Pointers, Sorting
 * Runtime: 537 ms | Memory: 47.4 MB | Lang: java
 * Submitted: 2026-07-09  (id 2061995463)  [earlier version kept for comparison]
 */
class Solution 
{
    public List<List<Integer>> fourSum(int[] nums, int target) 
    {
        int n=nums.length;
        Set<List<Integer>> set=new HashSet<>();

        for(int i=0; i<n; i++)
        {
            for(int j=i+1; j<n; j++)
            {
                Set<Long> hashSet= new HashSet<>();
                for(int k=j+1; k<n; k++)
                {
                    long sum=nums[i]+nums[j];
                    sum+=nums[k];
                    long fourth=target-sum;
                    if(hashSet.contains(fourth))
                    {
                        List<Integer> temp=new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k], (int)fourth));
                        Collections.sort(temp);
                        set.add(temp);
                    }
                    hashSet.add((long)nums[k]);
                }
            }
        }
        return new ArrayList<>(set);
    }
}
//Better Approach than brute force though just beats 5 percent lol
