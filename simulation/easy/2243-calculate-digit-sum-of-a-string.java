/*
 * 2243. Calculate Digit Sum of a String  [Easy]
 * https://leetcode.com/problems/calculate-digit-sum-of-a-string/
 * Tags: String, Simulation
 * Runtime: 2 ms | Memory: 41.9 MB | Lang: java
 * Submitted: 2025-08-03  (id 1722019410)
 */
class Solution 
{
    public String digitSum(String s, int k) 
    {
        if(s.length()<=k)
        return s;
        String str=s;
        while(true)
        {
            String ne="";
            int j=0;
            for(int i=0;i<str.length()/k;i++)
            {
                ne=ne+sum1(str.substring(j,j+k));
                j=j+k;
            }
            if(str.length()%k!=0)
            ne=ne+sum1(str.substring(j));
            if(ne.length()<=k)
            return ne;
            str=ne;
        }
    }


    public String sum1(String s1)
    {
        int sum=0;
        for(int i=0;i<s1.length();i++)
        {
            sum=sum+Integer.parseInt(s1.substring(i,i+1));
        }
        return String.valueOf(sum);
    }
}
