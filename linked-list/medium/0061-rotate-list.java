/*
 * 61. Rotate List  [Medium]
 * https://leetcode.com/problems/rotate-list/
 * Tags: Linked List, Two Pointers
 * Runtime: 0 ms | Memory: 42.5 MB | Lang: java
 * Submitted: 2025-09-14  (id 1770814022)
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
    public ListNode rotateRight(ListNode head, int k) 
    {
        ListNode node=head;
        int size=0;
        while(node!=null)
        {
            size++;
            node=node.next;
        }
        if(size==0||size==1)
        return head;
        k=k%size;
        k=size-k;
        if(k==0||k==size)
        return head;
        ListNode node2=head;

        for(int i=0;i<k-1;i++)
        node2=node2.next;

        ListNode newstart=node2.next;
        ListNode last=head;

        for(int i=0;i<size-1;i++)
        last=last.next;

        last.next=head;
        node2.next=null;
        head=newstart;
        return head;

    }
}
//lol
