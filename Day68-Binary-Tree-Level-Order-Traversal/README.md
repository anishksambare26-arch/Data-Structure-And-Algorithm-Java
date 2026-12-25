# Day68-Binary Tree Level Order Traversal

## Problem
Given the root of a binary tree, return the level order traversal of its nodes' values (from left to right, level by level).

## Approach
1. Add the root node to the queue.
2. Process all nodes at the current level.
3. Store their values in a separate list.
4. Add their left and right children to the queue.
5. Add the completed level to the final result.
6. Repeat until the queue becomes empty.

## Concept Learned
- Binary Tree
- Breadth-First Search (BFS)
- Queue (FIFO)
- Level-by-Level Traversal

## Example

**Input:**
```text
        3
       / \
      9   20
         /  \
        15   7
```

**Output:**
```text
[[3], [9, 20], [15, 7]]
```

