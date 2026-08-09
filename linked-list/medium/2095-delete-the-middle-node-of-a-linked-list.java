/*
 * 2095. Delete the Middle Node of a Linked List  [Medium]
 * https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/
 * Tags: Linked List, Two Pointers
 * Runtime: 4 ms | Memory: 65.6 MB | Lang: java
 * Submitted: 2025-09-14  (id 1770936769)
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
    public ListNode deleteMiddle(ListNode head) 
    {
        ListNode node1=head;
        int size=0;
        while(node1!=null)
        {
            size++;
            node1=node1.next;
        }
        if(size==1)
        return null;
        if(size==2)
        {
            head.next=null;
            return head;
        }
        ListNode node2=head;
        for(int i=0;i<size/2;i++)
        node2=node2.next;

        node2.val=node2.next.val;
        node2.next=node2.next.next;
        return head;
    }
}
