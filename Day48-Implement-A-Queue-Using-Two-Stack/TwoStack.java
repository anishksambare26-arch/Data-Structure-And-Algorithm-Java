import java.util.*;
public class TwoStack {
    static class Queue {
        // Two stacks are used to implement the queue
        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();
        // Add element to the queue
        void enqueue(int x) {
            // Push the new element into the first stack
            s1.push(x);
        }
        // Remove the front element from the queue
        int dequeue() {
            // Check if both stacks are empty
            if (s1.isEmpty() && s2.isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            // Transfer elements only when the second stack is empty
            if (s2.isEmpty()) {
                // Move all elements from s1 to s2
                // This reverses their order and maintains FIFO
                while (!s1.isEmpty()) {
                    s2.push(s1.pop());
                }
            }
            // Remove and return the front element
            return s2.pop();
        }
        // Return the front element without removing it
        int peek() {
            // Check if both stacks are empty
            if (s1.isEmpty() && s2.isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            // Transfer elements if the second stack is empty
            if (s2.isEmpty()) {
                // Reverse the order of elements
                while (!s1.isEmpty()) {
                    s2.push(s1.pop());
                }
            }
            // Return the top element of s2
            return s2.peek();
        }
        // Check whether the queue is empty
        boolean isEmpty() {
            // Queue is empty only when both stacks are empty
            return s1.isEmpty() && s2.isEmpty();
        }
        // Display all elements in queue order
        void display() {
            // Check if the queue has no elements
            if (s1.isEmpty() && s2.isEmpty()) {
                System.out.println("Queue is Empty");
                return;
            }
            System.out.print("Queue: ");
            // Print elements from s2 in reverse index order
            // This displays the front element first
            for (int i = s2.size() - 1; i >= 0; i--) {
                System.out.print(s2.get(i) + " ");
            }
            // Print elements from s1 in insertion order
            for (int i = 0; i < s1.size(); i++) {
                System.out.print(s1.get(i) + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        // Create a queue object
        Queue q = new Queue();
        // Insert elements into the queue
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        // Display the queue
        q.display(); // 10 20 30
        // Remove the front element
        System.out.println("Removed: " + q.dequeue()); // 10
        // Display the front element without removing it
        System.out.println("Front: " + q.peek()); // 20
        // Insert another element
        q.enqueue(40);
        // Display the updated queue
        q.display(); // 20 30 40
    }
}
