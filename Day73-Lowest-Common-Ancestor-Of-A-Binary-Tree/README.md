# Day73-Lowest Common Ancestor of a Binary Tree

## Problem
Given the root of a binary tree and two nodes `p` and `q`, find their Lowest Common Ancestor (LCA).

## Approach
1. If the current node is `null`, return `null`.
2. If the current node is either `p` or `q`, return the current node.
3. Recursively search in the left and right subtrees.
4. If both sides return a non-null node, the current root is the LCA.
5. Otherwise, return the non-null result.

## Concept Learned
- Binary Tree
- Recursion
- Depth First Search (DFS)
- Lowest Common Ancestor (LCA)
- Tree Traversal

## Example
Input:
```
        3
       / \
      5   1
     / \ / \
    6  2 0  8
      / \
     7   4
```
Example 1:
```
p = 5, q = 1
Output: 3
```
Example 2:
```
p = 5, q = 4
Output: 5
```
