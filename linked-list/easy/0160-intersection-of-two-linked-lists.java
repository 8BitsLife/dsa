/*
 * 160. Intersection of Two Linked Lists  [Easy]
 * https://leetcode.com/problems/intersection-of-two-linked-lists/
 * Tags: Hash Table, Linked List, Two Pointers
 * Runtime: 2 ms | Memory: 53.1 MB | Lang: java
 * Submitted: 2026-08-01  (id 2090543926)
 */
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution 
{
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
    {
        ListNode h1=headA;
        ListNode h2=headB;

        while(h1 != h2)
        {
            h1 =h1==null ? headB : h1.next;
            h2 =h2==null ? headA : h2.next; 
        }
        return h1;
    }
}
//loop through again and again
