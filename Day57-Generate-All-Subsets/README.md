# Day57 Generate All Subsets 

## Problem
Given an integer array `nums` containing unique elements, return all possible subsets (the power set).

## Approach
1. Start with an empty list called `current`.
2. Add a copy of `current` to the result at every recursive call.
3. Iterate through the remaining elements.
4. Add an element to the current subset.
5. Recursively explore the next elements.
6. Remove the last added element to backtrack and explore other possibilities.

## Concept Learned
- Backtracking
- Recursion
- Take and Undo approach
- ArrayList and nested ArrayList
- Recursive tree exploration
- Creating a copy using `new ArrayList<>(current)`

Example:
Input:
```
nums = [1, 2, 3]
```
Output:
```
[[], [1], [2], [1, 2], [3], [1, 3], [2, 3], [1, 2, 3]]
```
