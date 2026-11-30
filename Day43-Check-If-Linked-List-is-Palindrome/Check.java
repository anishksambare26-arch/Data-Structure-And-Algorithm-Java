class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}
public class Check {
    public static boolean isPalindrome(ListNode head) {
        // If the list is empty or has only one node, it is a palindrome
        if (head == null || head.next == null) return true;
        // 1. Find the middle of the linked list
        ListNode slow = head;
        ListNode fast = head;
        // Slow moves one step and fast moves two steps
        // When fast reaches the end, slow will be at the middle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // 2. Reverse the second half of the linked list
        // This allows us to compare both halves from their outer ends
        ListNode secondHalf = reverse(slow);
        // 3. Compare the first half with the reversed second half
        ListNode firstHalf = head;
        while (secondHalf != null) {
            // If corresponding values are different, it is not a palindrome
            if (firstHalf.val != secondHalf.val) {
                return false;
            }
            // Move both pointers to the next node
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }
        // If all values match, the linked list is a palindrome
        return true;
    }
    // Method to reverse a linked list
    public static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            // Store the next node before changing the link
            ListNode next = curr.next;
            // Reverse the current node's link
            curr.next = prev;
            // Move prev and curr one step forward
            prev = curr;
            curr = next;
        }
        // Prev becomes the new head of the reversed list
        return prev;
    }
    public static void main(String[] args) {
        // First test case: 1 -> 2 -> 2 -> 1
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);
        System.out.println(isPalindrome(head)); // true
        // Second test case: 1 -> 2 -> 3
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);
        head2.next.next = new ListNode(3);
        System.out.println(isPalindrome(head2)); // false
    }
}
