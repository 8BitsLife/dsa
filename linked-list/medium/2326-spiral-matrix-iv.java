/*
 * 2326. Spiral Matrix IV  [Medium]
 * https://leetcode.com/problems/spiral-matrix-iv/
 * Tags: Array, Linked List, Matrix, Simulation
 * Runtime: 7 ms | Memory: 133.8 MB | Lang: java
 * Submitted: 2026-03-08  (id 1942227219)
 */
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution 
{
    public int[][] spiralMatrix(int m, int n, ListNode head) 
    {
        int srow=0,scol=0,erow=m-1,ecol=n-1;
        int[][] ans=new int[m][n];
        ListNode temp=head;
        int value;
        while(srow<=erow&&scol<=ecol)
        {
            for(int j=scol;j<=ecol;j++)
            {
                if(temp==null)
                {
                    value=-1;
                }
                else
                {
                    value=temp.val;
                    temp=temp.next;
                }
                ans[srow][j]=value;
            }
            for(int i=srow+1;i<=erow;i++)
            {
                if(temp==null)
                {
                    value=-1;
                }
                else
                {
                    value=temp.val;
                    temp=temp.next;
                }
                ans[i][ecol]=value;
            }
            for(int j=ecol-1;j>=scol;j--)
            {
                if(srow==erow)
                    break;
                if(temp==null)
                {
                    value=-1;
                }
                else
                {
                    value=temp.val;
                    temp=temp.next;
                }
                ans[erow][j]=value;
            }
            for(int i=erow-1;i>srow;i--)
            {
                if(ecol==scol)
                    break;
                if(temp==null)
                {
                    value=-1;
                }
                else
                {
                    value=temp.val;
                    temp=temp.next;
                }
                ans[i][scol]=value;
            }
            srow++;
            scol++;
            erow--;
            ecol--;
        }

        return ans;
    }
}

//damn got this at once without any error 😭😭
