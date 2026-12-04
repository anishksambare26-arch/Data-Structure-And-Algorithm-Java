class Queue {
    int[] arr; // Array to store queue elements
    int front, rear, size, capacity;
    // Constructor to initialize the queue
    Queue(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0; // Points to the first element
        rear = -1; // Queue is initially empty
        size = 0;  // Current number of elements
    }
    // Add element to the rear of the queue
    void enqueue(int x) {
        // Check if the queue is full
        if (size == capacity) {
            System.out.println("Queue Overflow");
            return;
        }
        // Move rear circularly to the next position
        rear = (rear + 1) % capacity;
        // Insert the new element
        arr[rear] = x;
        size++; // Increase the number of elements
    }
    // Remove element from the front of the queue
    int dequeue() {
        // Check if the queue is empty
        if (size == 0) {
            System.out.println("Queue Underflow");
            return -1;
        }
        // Store the front element before removing it
        int x = arr[front];
        // Move front circularly to the next position
        front = (front + 1) % capacity;
        size--; // Decrease the number of elements
        return x;
    }
    // Return the front element without removing it
    int peek() {
        if (size == 0) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[front];
    }
    // Check whether the queue is empty
    boolean isEmpty() {
        return size == 0;
    }
    // Display all elements of the queue
    void display() {
        for (int i = 0; i < size; i++) {
            // Access elements in circular order
            System.out.print(arr[(front + i) % capacity] + " ");
        }
        System.out.println();
    }
}
public class Main {
    public static void main(String[] args) {
        // Create a circular queue of capacity 5
        Queue q = new Queue(5);
        // Insert elements into the queue
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display(); // Output: 10 20 30
        // Remove the front element
        System.out.println("Removed: " + q.dequeue()); // 10
        // Display the current front element
        System.out.println("Front: " + q.peek()); // 20
        // Display remaining queue elements
        q.display(); // Output: 20 30
    }
}
