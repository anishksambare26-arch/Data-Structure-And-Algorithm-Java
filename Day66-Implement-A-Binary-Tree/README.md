# Day66-Implement A Binary Tree 

## Problem
Implement a Binary Tree in Java that supports inserting nodes and performing three types of tree traversals: Inorder, Preorder, and Postorder.

## Approach
- Create a `Node` class containing data, left child, and right child.
- Use a `root` node to represent the starting point of the tree.
- Insert new nodes using **Level Order Insertion** with a Queue.
- Find the first available position from left to right and insert the new node.

## Concept Learned
- Binary Tree implementation.
- Node creation and tree structure.
- Level Order Insertion using Queue.
- Recursion in Binary Trees.
- Inorder, Preorder, and Postorder Traversals.
- Understanding how different traversal techniques visit tree nodes.


## Example
Input:
```
tree.insert(1);
tree.insert(2);
tree.insert(3);
tree.insert(4);
tree.insert(5);
```
Binary Tree:
```
        1
       / \
      2   3
     / \
    4   5
```
Output:
```
Inorder: 4 2 5 1 3
Preorder: 1 2 4 5 3
Postorder: 4 5 2 3 1
```
