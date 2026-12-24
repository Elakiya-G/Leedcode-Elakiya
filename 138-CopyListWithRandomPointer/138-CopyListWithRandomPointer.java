// Last updated: 12/24/2026, 9:58:02 AM
/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        if (head == null) {
            return null;
        }

        // Step 1: Create a copy of every node
        Node curr = head;

        while (curr != null) {
            Node newNode = new Node(curr.val);

            newNode.next = curr.next;
            curr.next = newNode;

            curr = newNode.next;
        }

        // Step 2: Set random pointers
        curr = head;

        while (curr != null) {

            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }

            curr = curr.next.next;
        }

        // Step 3: Separate original and copied lists
        Node dummy = new Node(0);
        Node copy = dummy;

        curr = head;

        while (curr != null) {

            copy.next = curr.next;
            copy = copy.next;

            curr.next = curr.next.next;
            curr = curr.next;
        }

        return dummy.next;
    }
}