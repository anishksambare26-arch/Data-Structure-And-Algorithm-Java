# Day 45-Reverse Nodes in K-Group

## Problem
Given the head of a singly linked list and an integer `k`, reverse the nodes of the linked list in groups of `k` nodes.

## Approach
1. First, check whether at least `k` nodes are available.
2. If fewer than `k` nodes remain, return the list without changing it.
3. Reverse the first `k` nodes using three pointers: `prev`, `currNode`, and `next`.
4. Recursively reverse the remaining groups.
5. Connect the tail of the reversed group to the next reversed group.
6. Return the new head of the linked list.

## Concept Learned
- Linked List Traversal
- Three-Pointer Technique
- Reversing Linked List Nodes
- Recursion
- Pointer Manipulation
- Connecting Reversed Groups

## Example
Input:
```
Linked List: 1 -> 2 -> 3 -> 4 -> 5
k = 2
```
Output:
```
2 -> 1 -> 4 -> 3 -> 5
```
