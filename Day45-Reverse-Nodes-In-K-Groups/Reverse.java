class ListNode {
    int val;
    ListNode next;
    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}
public class Reverse {
    public static ListNode reverseKGroup(ListNode head, int k) {
        // Step 1: Check if at least k nodes are available
        ListNode curr = head;
        int count = 0;
        // Traverse k nodes to check whether a complete group exists
        while (curr != null && count < k) {
            curr = curr.next;
            count++;
        }
        // If fewer than k nodes are left, keep them unchanged
        if (count < k) return head;
        // Step 2: Reverse the first k nodes
        ListNode prev = null;
        ListNode currNode = head;
        ListNode next = null;
        // Reverse the links of k nodes one by one
        for (int i = 0; i < k; i++) {
            // Store the next node before changing the link
            next = currNode.next;
            // Reverse the current node's link
            currNode.next = prev;
            // Move prev one step forward
            prev = currNode;
            // Move currNode to the next node
            currNode = next;
        }
        // Step 3: Connect the old head (now the tail)
        // to the reversed remaining groups
        head.next = reverseKGroup(currNode, k);
       // Return the new head of the reversed group
        return prev;
    }
    // Helper method to create a linked list from an array
    public static ListNode createList(int[] arr) {
        // Dummy node helps in building the linked list
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        // Create a new node for every array element
        for (int num : arr) {
            curr.next = new ListNode(num);
            curr = curr.next;
        }
        // Return the actual head, skipping the dummy node
        return dummy.next;
    }
    // Helper method to print the linked list
    public static void printList(ListNode head) {
        // Traverse and print each node
        while (head != null) {
            System.out.print(head.val);
            // Print an arrow between nodes
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Test 1: Reverse nodes in groups of 2
        ListNode l1 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.print("Original: ");
        printList(l1);
        ListNode result1 = reverseKGroup(l1, 2);
        // Expected: 2 -> 1 -> 4 -> 3 -> 5
        System.out.print("k = 2:    ");
        printList(result1);
        // Test 2: Reverse nodes in groups of 3
        ListNode l2 = createList(new int[]{1, 2, 3, 4, 5});
        ListNode result2 = reverseKGroup(l2, 3);
        // Expected: 3 -> 2 -> 1 -> 4 -> 5
        System.out.print("k = 3:    ");
        printList(result2);
        // Test 3: k = 1 means no reversal is needed
        ListNode l3 = createList(new int[]{1, 2, 3});
        ListNode result3 = reverseKGroup(l3, 1);
        // Expected: 1 -> 2 -> 3
        System.out.print("k = 1:    ");
        printList(result3);
    }
}
