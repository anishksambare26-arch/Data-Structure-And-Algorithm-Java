# Day46- Implementation of Stack Using Array 

## Problem
Implement a Stack data structure using an array in Java. 

## Approach
- Create an integer array of size 100 to store stack elements.
- Use a variable `top` to keep track of the top element.
- Initialize `top = -1` because the stack is initially empty.
- **Push:** Increment `top` and insert the new element.
- **Pop:** Return the top element and decrement `top`.
- **Peek:** Return the top element without removing it.
- **isEmpty:** Check whether `top` is less than 0.
- Handle Stack Overflow and Stack Underflow conditions.

## Concept Learned
- Stack Data Structure
- LIFO (Last In, First Out) principle
- Array-based Stack Implementation
- Push, Pop and Peek Operations
- Top Pointer Management
- Stack Overflow and Stack Underflow
- Time Complexity of Stack Operations: O(1)

## Example
Input:
```
push(10)
push(20)
push(30)
pop()
peek()
```
Output:
```
10 pushed into stack
20 pushed into stack
30 pushed into stack
30 popped from stack
Top element is: 20
```

