# Day59-Combination Sum

## Problem
Given an array of distinct positive integers `candidates` and a target integer `target`, find all unique combinations where the chosen numbers add up to the target.

## Approach
Used **Backtracking (Recursion)** with two choices at every index:

1. **Take the current element:**
   - Add the current candidate to the list.
   - Subtract its value from the remaining target.
   - Call recursion using the same index because elements can be reused.
   - Remove the element after returning (backtracking).

2. **Skip the current element:**
   - Ignore the current candidate.
   - Move to the next index.

## Concept Learned
- Backtracking and recursion.
- Take / Skip decision pattern.
- Reusing elements in recursive calls.
- Base cases and pruning unnecessary recursive paths.
- Understanding how to explore all possible combinations.

## Example
Input:
```
candidates = [2, 3, 6, 7]
target = 7
```

Output:
```
[[2, 2, 3], [7]]
```

