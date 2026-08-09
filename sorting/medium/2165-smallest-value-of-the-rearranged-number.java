/*
 * 2165. Smallest Value of the Rearranged Number  [Medium]
 * https://leetcode.com/problems/smallest-value-of-the-rearranged-number/
 * Tags: Math, Sorting
 * Runtime: 1 ms | Memory: 41 MB | Lang: java
 * Submitted: 2025-09-12  (id 1768646438)
 */
class Solution 
{
    public long smallestNumber(long num) 
    {
        if(num==0)
        return 0;
        int c=0;
        int check=1;
        if(num<0)
        {
            num=num*-1;
            check=-1;
        }
        for(long i=num;i>0;i/=10)
        c++;
        int arr[]=new int[c];
        int k=0;
    
        for(long i=num;i>0;i/=10)
        {
            int d=(int)(i%10);
            arr[k++]=d;
        }
        Arrays.sort(arr);
        long sum=0;
        if(check==1)
        {
            if(arr[0]==0)
            {
                for(int i=1;i<arr.length;i++) 
                {
                    if(arr[i]!=0)
                    {
                        int p=arr[0];
                        arr[0]=arr[i];
                        arr[i]=p;
                        break;
                    }
                }
            }
            k=0;
            for(int i=0;i<arr.length;i++)
            sum=sum*10+arr[k++];
            return sum;
        }
        else
        {
            k=arr.length;
            for(int i=0;i<arr.length;i++)
            sum=sum*10+arr[--k];
            return sum*-1;
        }
    }
}
