# Day69-  Maximum Depth of Binary Tree

## Problem
Given the root of a binary tree, find its maximum depth.

## Approach
1. If the root is `null`, return `0`.
2. Recursively calculate the depth of the left subtree.
3. Recursively calculate the depth of the right subtree.
4. Return `1 + Math.max(left, right)`.

## Concept Learned
- Binary Tree
- Recursion
- Depth First Search (DFS)
- Base Condition
- `Math.max()`
- Tree Depth and Height

## Example
Input:
```
        3
       / \
      9   20
         /  \
        15   7
```

Output:
```
3
```

