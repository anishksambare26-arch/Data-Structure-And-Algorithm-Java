# DAy60 Generate All Valid Parentheses

## Problem
Given an integer `n`, generate all combinations of `n` pairs of parentheses that are well-formed (valid).

## Approach
- Start with an empty string and `open = 0`, `close = 0`.
- Add an opening bracket `(` if `open < n`.
- Add a closing bracket `)` only if `close < open`.
- When the current string length becomes `2 * n`, add it to the result.
- Continue exploring all valid possibilities recursively.

## Concept Learned
- Backtracking and recursion.
- Generating valid combinations.
- Using constraints to avoid invalid choices.
- Understanding recursion trees.
- Base cases and recursive calls.

## Example:
Input:
```
n = 3
```
Output:
```
["((()))", "(()())", "(())()", "()(())", "()()()"]
```
