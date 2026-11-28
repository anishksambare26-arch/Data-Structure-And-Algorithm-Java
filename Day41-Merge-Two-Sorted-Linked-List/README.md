# Day41-Merge Two Sorted Linked Lists

## Problem
Given the heads of two sorted linked lists, merge them into a single sorted linked list and return its head.

## Approach
- Create a dummy node to simplify the merging process.
- Use a `curr` pointer to build the merged linked list.
- Compare the values of both linked lists.
- Attach the node with the smaller value to the merged list.
- Move the corresponding pointer forward.
- Repeat until one of the lists becomes empty.
- Attach the remaining nodes of the non-empty list.
- Return `dummy.next` as the head of the merged linked list.

## Concept Learned
- Linked List Traversal
- Dummy Node Technique
- Two Pointer Technique
- Pointer Manipulation
- Iterative Approach
- Merging Two Sorted Lists

## Example
Input:
```
List 1: 1 -> 2 -> 4 -> null
List 2: 1 -> 3 -> 4 -> null
```
Output:
```
1 -> 1 -> 2 -> 3 -> 4 -> 4 -> null
```

