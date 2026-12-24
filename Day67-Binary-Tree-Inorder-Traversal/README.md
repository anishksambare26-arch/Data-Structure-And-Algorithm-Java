# Day 67 – Binary Tree Inorder Traversal

## Problem
Given the root of a binary tree, return the inorder traversal of its nodes' values.

## Approach 1: Recursive
- Use recursion to traverse the binary tree.
- First, recursively visit the left subtree.
- Add the current node's value to the result.
- Finally, recursively visit the right subtree.
- Stop when the current node becomes `null`.

## Approach 2: Iterative
- Use a Stack to simulate recursive traversal.
- Push nodes while moving towards the leftmost node.
- Pop the top node and add its value to the result.
- Move to the right subtree.
- Repeat until the current node is null and the stack is empty.

## Concept Learned
- Binary Tree Traversal
- Inorder Traversal
- Recursion
- Stack Data Structure
- Iterative Tree Traversal


## Example

**Input:**
```text
    1
     \
      2
     /
    3
```

**Output:**
```text
[1, 3, 2]
```
