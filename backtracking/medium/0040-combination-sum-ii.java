/*
 * 40. Combination Sum II  [Medium]
 * https://leetcode.com/problems/combination-sum-ii/
 * Tags: Array, Backtracking
 * Runtime: 5 ms | Memory: 44.6 MB | Lang: java
 * Submitted: 2026-06-30  (id 2051571393)
 */
class Solution 
{
    public List<List<Integer>> combinationSum2(int[] candidates, int target) 
    {
        List<List<Integer>> ans =new ArrayList<>();
        Arrays.sort(candidates);

        findCom2(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }

    void findCom2(int idx, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds)
    {
        if(target==0)
        {
            ans.add(new ArrayList<>(ds));
            return;
        }

        for(int i=idx; i<arr.length; i++)
        {
            if(i>idx && arr[i]==arr[i-1]) continue;
            if(arr[i]>target) break;

            ds.add(arr[i]);
            findCom2(i+1, arr, target-arr[i], ans, ds);
            ds.remove(ds.size()-1);
        }
    }
}

//Done by Pick Not Pick by Subsequence instead of using hashset of list lol_xd
