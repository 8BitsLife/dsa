/*
 * 39. Combination Sum  [Medium]
 * https://leetcode.com/problems/combination-sum/
 * Tags: Array, Backtracking
 * Runtime: 2 ms | Memory: 45.7 MB | Lang: java
 * Submitted: 2026-06-29  (id 2050428570)
 */
class Solution 
{
    public List<List<Integer>> combinationSum(int[] candidates, int target) 
    {
        List<List<Integer>> ans=new ArrayList<>();
        findC(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }

    void findC(int i, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds)
    {
        if(i==arr.length)
        {
            if(target==0)
            {
                ans.add(new ArrayList<>(ds));
            }
            return;
        }

        if(arr[i]<=target)
        {
            ds.add(arr[i]);
            findC(i,arr,target-arr[i],ans,ds);  //Pick Condition
            ds.remove(ds.size()-1);
        }
        findC(i+1,arr,target,ans,ds); //Not Pick Condition

    }
}

//Done by Pick and Not Pick letsss gooo
