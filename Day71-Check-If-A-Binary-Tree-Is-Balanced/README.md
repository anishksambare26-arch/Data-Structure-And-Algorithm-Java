# Day71-Check If A Binary Tree is Balanced

## Problem
Given the root of a binary tree, determine whether the tree is height-balanced.

## Approach
- Use recursion to calculate the height of each subtree.
- If the node is `null`, return `0`.
- Recursively calculate the height of the left and right subtrees.
- If either subtree returns `-1`, the tree is already unbalanced.
- Check whether the absolute difference between the left and right heights is greater than `1`.
- If it is, return `-1`.
- Otherwise, return the maximum height of both subtrees plus `1`.
- Finally, if the result is not `-1`, the tree is balanced.

## Concept Learned
- Binary Tree
- Recursion
- Height of a Binary Tree
- Height-Balanced Binary Tree
- Optimized Bottom-Up Tree Traversal
- Early Termination Using `-1`

## Example
Input:
```
       1
      / \
     2   3
    /
   4
```
Output:
```
true
```

After adding another node:

```
       1
      / \
     2   3
    /
   4
  /
 5
```
Output:
```
false
```


