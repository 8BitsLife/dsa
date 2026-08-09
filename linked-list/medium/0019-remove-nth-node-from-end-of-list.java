/*
 * 19. Remove Nth Node From End of List  [Medium]
 * https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 * Tags: Linked List, Two Pointers
 * Runtime: 0 ms | Memory: 41.8 MB | Lang: java
 * Submitted: 2025-09-14  (id 1770682008)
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
    public ListNode removeNthFromEnd(ListNode head, int n) 
    {
        int size =0;
        ListNode node=head;
        while (node!=null)
        {
            size++;
            node=node.next;
        }
        if(size==n)
        {
            head=head.next;
            return head;
        }
        int index=size-n;
        ListNode cur=head;

        for(int i=0;i<index-1;i++)
        {
            cur=cur.next;
        }
        cur.next=cur.next.next;
        return head;
    }
}
//lol just completed singly linked list
