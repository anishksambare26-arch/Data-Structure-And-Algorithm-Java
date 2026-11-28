class ListNode {
    int val;
    ListNode next;
    // Constructor to create a new node
    ListNode(int val) {
        this.val = val;
    }
}
public class Merge {
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // Create a dummy node to simplify merging
        ListNode dummy = new ListNode(0);
        // Current pointer to build the merged linked list
        ListNode curr = dummy;
        // Continue until one of the lists becomes empty
        while (list1 != null && list2 != null) {
            // Compare the values of both lists
            if (list1.val <= list2.val) {
                // Attach the smaller node from list1
                curr.next = list1;
                // Move list1 to its next node
                list1 = list1.next;
            } else {
                // Attach the smaller node from list2
                curr.next = list2;
                // Move list2 to its next node
                list2 = list2.next;
            }

            // Move curr forward to the newly attached node
            curr = curr.next;
        }

        // Attach the remaining nodes of the non-empty list
        if (list1 != null) {
            curr.next = list1;
        } else {
            curr.next = list2;
        }

        // Return the merged list, skipping the dummy node
        return dummy.next;
    }
    // Method to print the linked list
    public static void printList(ListNode head) {
        // Traverse the list until the end
        while (head != null) {
            System.out.print(head.val + " -> ");
            // Move to the next node
            head = head.next;
        }
        // Mark the end of the linked list
        System.out.println("null");
    }
    public static void main(String[] args) {
        // Create the first sorted linked list: 1 -> 2 -> 4
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(4);
        // Create the second sorted linked list: 1 -> 3 -> 4
        ListNode l2 = new ListNode(1);
        l2.next = new ListNode(3);
        l2.next.next = new ListNode(4);
        // Merge both sorted linked lists
        ListNode merged = mergeTwoLists(l1, l2);
        // Print the merged linked list
        printList(merged);
    }
}
