# Day47-Circular Queue Implementation in Java

## Problem
 The queue should support insertion, deletion, accessing the front element, checking whether it is empty, and displaying elements.

## Approach
- Created an array to store queue elements.
- Used `front` to track the first element and `rear` to track the last element.
- Used `size` to maintain the current number of elements.
- Used the modulo (`%`) operator to move front and rear circularly.
- Checked for Queue Overflow before insertion and Queue Underflow before deletion.

## Concepts Learned
- Circular Queue implementation using arrays.
- FIFO (First In First Out) principle.
- Working of the modulo (`%`) operator.
- Queue Overflow and Underflow conditions.
- Managing front and rear pointers.
- Reusing empty spaces in an array.

## Example
**Input Operations:**
```java
q.enqueue(10);
q.enqueue(20);
q.enqueue(30);
q.display();

q.dequeue();
q.peek();
q.display();
```
**Output:**
```text
10 20 30
Removed: 10
Front: 20
20 30
```
