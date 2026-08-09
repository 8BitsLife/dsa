/*
 * 206. Reverse Linked List  [Easy]
 * https://leetcode.com/problems/reverse-linked-list/
 * Tags: Linked List, Recursion
 * Runtime: 0 ms | Memory: 42.5 MB | Lang: java
 * Submitted: 2025-09-14  (id 1770738551)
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
    public ListNode reverseList(ListNode head) 
    {
        ListNode curr=head;
        ListNode prev=null;
        
        while(curr!=null)
        {
            head=head.next;
            curr.next=prev;
            prev=curr;
            curr=head;
        }
        return prev;
    }
}
