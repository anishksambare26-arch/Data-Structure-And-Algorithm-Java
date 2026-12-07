# Day50-Next Greater Element

## Problem
Given an array of integers, find the Next Greater Element for every element.

## Approach
- Traverse the array from right to left.
- Use a Stack to store possible greater elements.
- Remove all elements from the stack that are smaller than or equal to the current element.
- If the stack is empty, store `-1`.
- Otherwise, the top element of the stack is the Next Greater Element.
- Push the current element into the stack.

## Concept Learned
- Stack data structure
- Monotonic Stack (Decreasing Stack)
- Array traversal from right to left
- Optimizing problems using Stack

## Example
Input:
```
arr = [4, 5, 2, 25]
```
Output:
```
[5, 25, 25, -1]
```
