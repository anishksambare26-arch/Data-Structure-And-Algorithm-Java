# Day74- Validate A Binary Search Tree

## Problem
Given the root of a binary tree, determine whether it is a valid Binary Search Tree (BST).

## Approach
1. If the current node is `null`, return `true`.
2. Check whether the node's value is within the allowed minimum and maximum range.
3. If the value violates the range, return `false`.
4. Recursively check the left subtree by updating the maximum value to the current node's value.
5. Recursively check the right subtree by updating the minimum value to the current node's value.
6. Return `true` only if both subtrees are valid.

## Concept Learned
- Binary Search Tree (BST) properties.
- Recursive tree traversal.
- Validating nodes using minimum and maximum boundaries.
- Understanding how ancestor values affect BST validity.
- Time and space complexity of recursive algorithms.

## Example
Input 1:
```
    2
   / \
  1   3
```
Output:
```
true
```
Input 2:
```
    5
   / \
  1   4
     / \
    3   6
```
Output:
```
false
```


