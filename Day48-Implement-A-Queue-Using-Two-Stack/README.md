# Day48- Implement A Queue Using Two Stacks 

## Problem
Implement a Queue data structure using two Stacks in Java. The queue should follow the FIFO (First In, First Out) principle and support basic operations such as enqueue, dequeue, peek, isEmpty, and display.

## Approach
- Use two stacks, `s1` and `s2`, to implement the queue.
- **Enqueue:** Insert new elements into `s1` using `push()`.
- **Dequeue:** If `s2` is empty, transfer all elements from `s1` to `s2`. Then remove the top element from `s2` using `pop()`.
- **Peek:** Return the top element of `s2` without removing it. Transfer elements if `s2` is empty.
- **isEmpty:** Check whether both stacks are empty.
- **Display:** Print elements from both stacks in the correct queue order.

## Concept Learned
- Stack and Queue data structures.
- Difference between LIFO and FIFO.
- Implementing a Queue using two Stacks.
- Stack operations: `push()`, `pop()`, and `peek()`.
- Amortized Time Complexity.
- Maintaining FIFO order using two LIFO structures.

## Example
Input:
```
enqueue(10)
enqueue(20)
enqueue(30)
dequeue()
peek()
enqueue(40)
```
Output:
```
Queue: 10 20 30
Removed: 10
Front: 20
Queue: 20 30 40
```
