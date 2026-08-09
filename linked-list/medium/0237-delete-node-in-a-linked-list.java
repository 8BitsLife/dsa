/*
 * 237. Delete Node in a Linked List  [Medium]
 * https://leetcode.com/problems/delete-node-in-a-linked-list/
 * Tags: Linked List
 * Runtime: 0 ms | Memory: 44.3 MB | Lang: java
 * Submitted: 2025-09-14  (id 1770878919)
 */
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution 
{
    public void deleteNode(ListNode node) 
    {
        node.val=node.next.val;//copying the front element to our main node
        node.next=node.next.next;//skipping the front element wrt the main node
    }
}
