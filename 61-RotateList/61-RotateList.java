// Last updated: 12/24/2026, 9:59:05 AM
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
class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Find length
        int length = 1;
        ListNode current = head;

        while (current.next != null) {
            current = current.next;
            length++;
        }

        // Avoid unnecessary rotations
        k = k % length;

        if (k == 0) {
            return head;
        }

        // Make the list circular
        current.next = head;

        // Find the new last node
        int steps = length - k;
        current = head;

        for (int i = 1; i < steps; i++) {
            current = current.next;
        }

        // New head
        head = current.next;

        // Break the circle
        current.next = null;

        return head;
    }
}