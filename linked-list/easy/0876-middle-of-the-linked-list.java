/*
 * 876. Middle of the Linked List  [Easy]
 * https://leetcode.com/problems/middle-of-the-linked-list/
 * Tags: Linked List, Two Pointers
 * Runtime: 0 ms | Memory: 41.1 MB | Lang: java
 * Submitted: 2025-09-14  (id 1770928664)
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
    public ListNode middleNode(ListNode head) 
    {
        ListNode node1=head;
        int size=0;
        while(node1!=null)
        {
            size++;
            node1=node1.next;
        }
        ListNode node2=head;
        for(int i=0;i<size/2;i++)
        node2=node2.next;
        return node2;
    }
}
