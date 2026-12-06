# Day49-Implement A Min Stack

## Problem
Design a stack that supports push, pop, top, and retrieving the minimum element in constant time O(1).

## Approach
Used two stacks to solve the problem:
- **Main Stack:** Stores all the elements.
- **Min Stack:** Keeps track of the minimum elements.

## Concept Learned
- Stack data structure in Java
- Using two stacks together
- Java Stack methods (`push()`, `pop()`, `peek()`)
- Maintaining minimum elements efficiently
- Handling duplicate minimum values

## Example
Input:
```
push(5)
push(2)
push(8)
push(1)
getMin()
pop()
getMin()
top()
```
Output:
```
Min: 1
Min after pop: 2
Top: 8
```

