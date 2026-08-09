/*
 * 1721. Swapping Nodes in a Linked List  [Medium]
 * https://leetcode.com/problems/swapping-nodes-in-a-linked-list/
 * Tags: Linked List, Two Pointers
 * Runtime: 1 ms | Memory: 118.4 MB | Lang: java
 * Submitted: 2026-03-11  (id 1945207744)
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
    public ListNode swapNodes(ListNode head, int k) 
    {
        ListNode a=head;
        ListNode b=head;

        for(int i=1;i<k;i++)
            b=b.next;
        
        ListNode saveFirst=b;
        
        while(b!=null && b.next!=null)
        {
            a=a.next;
            b=b.next;
        }
        
        ListNode saveLast=a;

        int temp=saveFirst.val;
        saveFirst.val=saveLast.val;
        saveLast.val=temp;
        
        return head;
    }
}

//using two pointers- fast and slow pointer, god dayum
