/*
 * 92. Reverse Linked List II  [Medium]
 * https://leetcode.com/problems/reverse-linked-list-ii/
 * Tags: Linked List
 * Runtime: 0 ms | Memory: 43.3 MB | Lang: java
 * Submitted: 2026-03-10  (id 1943788401)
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
    public ListNode reverseBetween(ListNode head, int left, int right) 
    {
        if(head==null||head.next==null||left==right)
        {
            return head;
        }
        int i=1; //taking linked list as 1-indexed

        ListNode curr=head;
        ListNode prev=null;

        while(curr!=null&&i!=left)
        {
            prev=curr;
            curr=curr.next;
            i++;
        }

        ListNode pointerToStart=prev;//storing nodes for future combination of lists
        ListNode start=curr;

        while(curr!=null&&i!=right+1)
        {
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
            i++;
        }

        start.next=curr;

        if(pointerToStart==null)
            return prev;
        else
            pointerToStart.next=prev;
            
        return head;
    }
}
