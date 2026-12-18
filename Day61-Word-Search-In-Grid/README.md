# Day61-Word Search In Grid

## Problem
Given a 2D character grid `board` and a string `word`, determine whether the word exists in the grid.

## Approach
1. Traverse every cell in the board.
2. If a cell matches the first character of the word, start DFS.
3. Check whether the current character matches the required character.
4. Explore all four possible directions.
5. If all characters match, return `true`; otherwise, return `false`.

## Concept Learned
- Depth-First Search (DFS)
- Backtracking
- Recursion
- Matrix Traversal
- Visited Cell Tracking
- Base Cases in Recursion

## Example

Input:
```
board = [
  ['A','B','C','E'],
  ['S','F','C','S'],
  ['A','D','E','E']
]

word = "ABCCED"
```
Output:
```
true
```
