class ListNode {
    int val;       // Stores the value of the current node
    ListNode next; // Points to the next node
    ListNode(int val) {
        this.val = val;
        this.next = null; // Initially, the next node is null
    }
}
public class Add {
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // Dummy node to make creating the result list easier
        ListNode dummy = new ListNode(0);
        // Current pointer to build the result linked list
        ListNode curr = dummy;
        // Stores the carry when the sum is greater than 9
        int carry = 0;
        // Continue until both lists are finished and no carry remains
        while (l1 != null || l2 != null || carry != 0) {
            // Start the sum with the previous carry
            int sum = carry;
            // If the first list has a node, add its value
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next; // Move to the next node
            }
            // If the second list has a node, add its value
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next; // Move to the next node
            }
            // Calculate the new carry
            carry = sum / 10;

            // Store only the last digit in the new node
            curr.next = new ListNode(sum % 10);

            // Move curr to the newly created node
            curr = curr.next;
        }
        // Return the actual result list, skipping the dummy node
        return dummy.next;
    }
    // Helper method to create a linked list from an array
    public static ListNode createList(int[] arr) {
        // Dummy node to simplify linked list creation
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        // Traverse the array and create a node for each element
        for (int num : arr) {
            curr.next = new ListNode(num);
            curr = curr.next;
        }
        // Return the actual linked list
        return dummy.next;
    }
    // Helper method to print the linked list
    public static void printList(ListNode head) {
        // Traverse the list until the end
        while (head != null) {
            System.out.print(head.val);
            // Print an arrow between nodes
            if (head.next != null) {
                System.out.print(" -> ");
            }
            head = head.next; // Move to the next node
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Create first linked list: 2 -> 4 -> 3 (represents 342)
        ListNode l1 = createList(new int[]{2, 4, 3});
        // Create second linked list: 5 -> 6 -> 4 (represents 465)
        ListNode l2 = createList(new int[]{5, 6, 4});
        // Add both numbers using the addTwoNumbers method
        ListNode result = addTwoNumbers(l1, l2);
        // Print the resulting linked list
        System.out.print("Result: ");
        printList(result); // Expected output: 7 -> 0 -> 8
    }
}
