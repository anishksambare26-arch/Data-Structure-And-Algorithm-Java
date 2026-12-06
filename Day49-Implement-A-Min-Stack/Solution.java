import java.util.*;
// This is your DSA class - same as LeetCode, no main here
class MinStack {
    // Main stack stores all the elements
    Stack<Integer> stack;
    // Min stack keeps track of the minimum elements
    Stack<Integer> minStack;
    // Constructor initializes both stacks
    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }
    // Push adds an element to the stack
    public void push(int val) {
        // Add the element to the main stack
        stack.push(val);
        // If minStack is empty or the new value
        // is smaller than or equal to the current minimum
        if (minStack.isEmpty() || val <= minStack.peek()) {
            // Add the new minimum to minStack
            minStack.push(val);
        }
    }
    // Pop removes the top element from the stack
    public void pop() {
        // Remove the top element from the main stack
        int removed = stack.pop();
        // Check if the removed element is the current minimum
        if (removed == minStack.peek()) {
            // Remove it from minStack as well
            minStack.pop();
        }
    }
    // Top returns the top element without removing it
    public int top() {
        return stack.peek();
    }
    // getMin returns the smallest element in the stack
    public int getMin() {
        return minStack.peek();
    }
}
// This main is ONLY for VS Code to run and check
public class Main {
    public static void main(String[] args) {
        // Create an object of MinStack
        MinStack s = new MinStack();
        // Insert elements into the stack
        s.push(5);
        s.push(2);
        s.push(8);
        s.push(1);
        // Print the current minimum element
        System.out.println("Min: " + s.getMin()); // 1
        // Remove the top element (1)
        s.pop();
        // Print the updated minimum element
        System.out.println("Min after pop: " + s.getMin()); // 2
        // Print the current top element
        System.out.println("Top: " + s.top()); // 8
    }
}
