# Day75-Serialize and Deserialize Binary Tree

## Problem
Implement two functions to serialize and deserialize a binary tree.

## Approach
## 1. Serialization
- Use a `StringBuilder` to store the result.
- Visit the root node first.
- Recursively traverse the left and right subtrees.
- Append `"null"` whenever a node is missing.
- Return the generated string.

## 2. Deserialization
- Split the serialized string using commas.
- Store the elements in a Queue.
- Use recursion to reconstruct the tree.
- If the current value is `"null"`, return null.
- Otherwise, create a new node and recursively build its left and right children.

## Concept Learned
- Binary Tree
- Preorder Traversal (DFS)
- Tree Serialization and Deserialization
- Recursion and Backtracking through Tree Structure
- StringBuilder
- Queue
- Handling Null Nodes

## Example
Input Tree:
```
        1
       / \
      2   3
         / \
        4   5
```
Serialized Output:
```
1,2,null,null,3,4,null,null,5,null,null,
```
Deserialized Output:
```
        1
       / \
      2   3
         / \
        4   5
```
Verification:
```
Serialized: 1,2,null,null,3,4,null,null,5,null,null,
Deserialized then serialized: 1,2,null,null,3,4,null,null,5,null,null,
```



