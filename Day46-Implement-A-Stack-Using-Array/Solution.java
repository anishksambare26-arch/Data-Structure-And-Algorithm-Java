class Stack {
    int max = 100;                  // Maximum size of the stack
    int top;                        // Keeps track of the top element
    int arr[] = new int[max];       // Array used to store stack elements
    // Constructor: Initially, the stack is empty
    Stack() {
        top = -1;
    }
    // Checks whether the stack is empty
    boolean isEmpty() {
        return (top < 0);
    }
    // Push operation: Adds an element to the top of the stack
    boolean push(int x) {
        // Check if the stack is full
        if (top >= (max - 1)) {
            System.out.println("Stack Overflow");
            return false;
        } else {
            // Increase top and insert the new element
            arr[++top] = x;
            System.out.println(x + " pushed into stack");
            return true;
        }
    }
    // Pop operation: Removes and returns the top element
    int pop() {
        // Check if the stack is empty
        if (top < 0) {
            System.out.println("Stack Underflow");
            return 0;
        } else {
            // Store the top element and then decrease top
            int x = arr[top--];
            return x;
        }
    }
    // Peek operation: Returns the top element without removing it
    int peek() {
        // Check if the stack is empty
        if (top < 0) {
            System.out.println("Stack is Empty");
            return 0;
        } else {
            // Return the element present at the top
            return arr[top];
        }
    }
}

public class Main {
    public static void main(String args[]) {
        // Create a new Stack object
        Stack s = new Stack();
        // Insert elements into the stack
        s.push(10);
        s.push(20);
        s.push(30);
        // Remove and print the top element
        System.out.println(s.pop() + " popped from stack");
        // Display the current top element
        System.out.println("Top element is: " + s.peek());
    }
}
