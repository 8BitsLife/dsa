/*
 * 1291. Sequential Digits  [Medium]
 * https://leetcode.com/problems/sequential-digits/
 * Tags: Enumeration
 * Runtime: 0 ms | Memory: 42.3 MB | Lang: java
 * Submitted: 2026-07-16  (id 2070444616)
 */
class Solution 
{
    public List<Integer> sequentialDigits(int low, int high) 
    {
        List<Integer> list=new ArrayList<>();

        String s="123456789";
        String l=String.valueOf(low);
        String h=String.valueOf(high);

        for(int i=l.length(); i<=h.length(); i++)
        {
            for(int j=0; j<=9-i; j++)
            {
                int num=Integer.parseInt(s.substring(j,j+i));
                if(num>=low && num<=high)
                    list.add(num);
            }
        }
        return list;
    }
}
//sol needed inspiration ig
