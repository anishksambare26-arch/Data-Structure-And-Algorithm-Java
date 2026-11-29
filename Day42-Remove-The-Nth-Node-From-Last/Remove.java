class ListNode {
    int val;
    ListNode next;
    // Constructor to create a new node
    ListNode(int val) {
        this.val = val;
    }
}
public class Remove {
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        // Create a dummy node before the head
        // This makes deleting the first node easier
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        // Initialize fast and slow pointers at dummy
        ListNode fast = dummy;
        ListNode slow = dummy;
        // Move fast pointer n+1 steps ahead
        // This creates a gap between fast and slow
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        // Move both pointers one step at a time
        // When fast reaches null, slow will be
        // just before the node we want to delete
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        // Delete the nth node from the end
        // by connecting slow to the next node
        slow.next = slow.next.next;

        // Return the updated linked list
        return dummy.next;
    }
    // Method to print the linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // Create a linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        // Remove the 2nd node from the end
        int n = 2;

        ListNode result = removeNthFromEnd(head, n);

        // Print the updated linked list
        printList(result); // 1 -> 2 -> 3 -> 5 -> null
    }
}
