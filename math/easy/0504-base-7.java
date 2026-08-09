/*
 * 504. Base 7  [Easy]
 * https://leetcode.com/problems/base-7/
 * Tags: Math, String
 * Runtime: 1 ms | Memory: 41.5 MB | Lang: java
 * Submitted: 2025-08-03  (id 1722080247)
 */
class Solution 
{
    public String convertToBase7(int num) 
    {
        int check=1;
        StringBuilder str=new StringBuilder();
        if(num==0)
        return "0";
        if(num<0)
        {
            check=-1;
            num=num*-1;
        }
        for(int i=num;i>0;i=i/7)
        {
            str.append(i%7);
        }
        str=str.reverse();
        if(check==-1)
        return str.insert(0,"-").toString();
        return str.toString();
    }
}
