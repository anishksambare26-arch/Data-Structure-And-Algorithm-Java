# Day58-Generate All Permutations 

## Problem
Given an array of distinct integers `nums`, return all possible permutations of the array.

## Approach
1. Create an empty list `curr` to store the current permutation.
2. Create a boolean array `used[]` to track which elements have already been selected.
3. Iterate through the array and skip elements that are already used.
4. Select an unused element, mark it as used, and add it to `curr`.
5. Recursively generate the remaining permutations.
6. Once the permutation is complete, add a copy of `curr` to the result.
7. Backtrack by removing the last element and marking it unused.

## Concept Learned
- Backtracking
- Recursion
- Boolean Array (`used[]`)
- State Management
- Making and Undoing Choices
- Permutations vs Subsets

## Example
Input:
```
[1, 2, 3]
```
Output:
```
[[1, 2, 3], [1, 3, 2],
 [2, 1, 3], [2, 3, 1],
 [3, 1, 2], [3, 2, 1]]
```



