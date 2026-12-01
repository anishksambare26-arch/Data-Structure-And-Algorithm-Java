# Day44-Add Two Numbers Represented By Linked List

## Problem
Given two non-empty linked lists representing two non-negative integers in reverse order, 
add the two numbers and return the sum as a linked list.

## Approach
- Create a dummy node to build the result linked list.
- Use a `carry` variable to store extra values during addition.
- Traverse both linked lists simultaneously.
- Add the values of both nodes along with the previous carry.
- Use `sum % 10` to get the digit to store in the new node.
- Use `sum / 10` to calculate the next carry.
- Move to the next nodes and repeat until both lists are finished and no carry remains.
- Return `dummy.next` as the result.

## Concept Learned
- Linked List Traversal
- Dummy Node Technique
- Carry Handling
- Modulo (`%`) and Integer Division (`/`)
- Creating and Connecting New Nodes
- Handling Linked Lists of Different Lengths

## Example

**Input:**
```text
l1 = 2 -> 4 -> 3
l2 = 5 -> 6 -> 4
```

**Output:**
```text
7 -> 0 -> 8
```
