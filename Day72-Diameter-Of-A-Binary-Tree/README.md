# Day73-Diameter of Binary Tree

## Problem
Given the root of a binary tree, find the diameter of the tree.

## Approach
- Use recursion to calculate the height of each subtree.
- Find the height of the left and right subtrees.
- Calculate the diameter passing through the current node using `leftHeight + rightHeight`.
- Update `maxDiameter` whenever a larger diameter is found.

## Concept Learned
- Binary Tree
- Depth First Search (DFS)
- Recursion
- Tree Height Calculation
- Maximum Diameter of a Binary Tree

## Example
Input:
```
        1
       / \
      2   3
     / \
    4   5
```
Output:
```
Diameter: 3
```

