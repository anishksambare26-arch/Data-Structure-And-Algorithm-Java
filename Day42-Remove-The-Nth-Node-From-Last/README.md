# Day42-Remove Nth Node From End of List

## Problem
Given the head of a singly linked list and an integer `n`, remove the nth node from the end of the list and return the updated linked list.

## Approach
- Create a dummy node before the head to handle edge cases easily.
- Initialize two pointers, `fast` and `slow`, at the dummy node.
- Move the fast pointer `n + 1` steps ahead to maintain a fixed gap.
- Move both pointers together until fast reaches null.
- The slow pointer will now be just before the node to be deleted.
- Skip the target node by updating `slow.next = slow.next.next`.
- Return `dummy.next` as the updated head.

## Concept Learned
- Two-Pointer Technique (Fast and Slow Pointers).
- Dummy Node in Linked Lists.
- Linked List Traversal.
- Node Deletion using Pointer Manipulation.
- Maintaining a fixed gap between two pointers.

## Example
Input:
```
List: 1 -> 2 -> 3 -> 4 -> 5
n = 2
```
Output:
```
1 -> 2 -> 3 -> 5 -> null
```
