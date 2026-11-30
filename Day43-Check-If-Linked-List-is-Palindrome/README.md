# Day43-Palindrome Linked List

## Problem
Given the head of a singly linked list, determine whether the linked list is a palindrome. A palindrome reads the same forward and backward.

## Approach
1. Use slow and fast pointers to find the middle of the linked list.
2. Reverse the second half of the linked list.
3. Compare the first half with the reversed second half.
4. If all corresponding values match, return `true`; otherwise, return `false`.

## Concept Learned
- Slow and Fast Pointer Technique (Two Pointers).
- Finding the middle of a linked list.
- Reversing a linked list using three pointers (`prev`, `curr`, `next`).
- Comparing two halves of a linked list.
- In-place linked list manipulation.

## Example
Example 1:
Input: `1 → 2 → 2 → 1`

Output: `true`

Example 2:

Input: `1 → 2 → 3`

Output: `false`
