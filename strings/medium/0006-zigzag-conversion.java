/*
 * 6. Zigzag Conversion  [Medium]
 * https://leetcode.com/problems/zigzag-conversion/
 * Tags: String
 * Runtime: 6 ms | Memory: 46.6 MB | Lang: java
 * Submitted: 2026-03-08  (id 1941835636)
 */
class Solution 
{
    public String convert(String s, int numRows) 
    {
        StringBuilder[] sbArray=new StringBuilder[numRows];
        for(int i=0;i<sbArray.length;i++)
        {
            sbArray[i]=new StringBuilder("");
        }
        int i=0;


        while(i<s.length())
        {
            for(int index=0;index<numRows&&i<s.length() ;index++)
            {
                sbArray[index].append(s.charAt(i++));
            }
            for(int index=numRows-2;index>0&&i<s.length();index--)
            {
                sbArray[index].append(s.charAt(i++));
            }
        }
        StringBuilder sb=new StringBuilder();
        for(i=0;i<sbArray.length;i++)
        {
            sb.append(sbArray[i]);
        }

        return sb.toString();
    }
}
