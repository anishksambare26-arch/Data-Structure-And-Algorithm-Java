# Day 70 – Check If Two Trees Are Identical

## Problem
Given the roots of two binary trees, check whether they are identical.

## Approach
1. If both nodes are `null`, return `true`.
2. If one node is `null`, return `false`.
3. Compare the values of both nodes. If they differ, return `false`.
4. Recursively compare the left subtrees.
5. Recursively compare the right subtrees.
6. Return `true` only if both subtrees are identical.

## Concept Learned
- Binary Tree Recursion
- Tree Structure Comparison
- Base Cases in Recursion
- Recursive Traversal of Left and Right Subtrees

## Example
Input:

Tree 1:
```
    1
   / \
  2   3
```

Tree 2:
```
    1
   / \
  2   3
```

Output:
```
true
```

