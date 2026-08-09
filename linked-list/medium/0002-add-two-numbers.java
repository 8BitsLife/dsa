/*
 * 2. Add Two Numbers  [Medium]
 * https://leetcode.com/problems/add-two-numbers/
 * Tags: Linked List, Math, Recursion
 * Runtime: 1 ms | Memory: 46.5 MB | Lang: java
 * Submitted: 2026-06-28  (id 2048620596)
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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) 
    {
        ListNode temp= new ListNode(0);
        int carry=0;
        ListNode head=temp;

        while(l1!=null||l2!=null||carry!=0)
        {
            int num1,num2,sum,toAdd;

            if(l1!=null) num1=l1.val;
            else num1=0;
            if(l2!=null) num2=l2.val;
            else num2=0;

            sum=num1+num2+carry;
            toAdd=sum%10;
            if(sum>9)
            carry=1;
            else
            carry=0;

            ListNode newNode=new ListNode(toAdd);
            temp.next=newNode;
            temp=temp.next;

            if(l1!=null) l1=l1.next;
            if(l2!=null) l2=l2.next;
        }
        temp=null;
        return head.next;
    }
}
