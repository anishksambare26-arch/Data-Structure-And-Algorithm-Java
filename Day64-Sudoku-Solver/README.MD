# Day64-Sudoku Solver 

## Problem
Given a 9×9 Sudoku board containing digits from `'1'` to `'9'` and empty cells represented by `'.'`, solve the Sudoku by filling all empty cells.

## Approach
1. Traverse the board to find an empty cell (`'.'`).
2. Try placing numbers from `'1'` to `'9'` in that cell.
3. Check whether the number is valid in its row, column, and 3×3 box.
4. If valid, place the number and recursively solve the remaining board.
5. If the recursive call fails, undo the placement and try another number.
6. If no empty cells remain, the Sudoku is solved.

## Concept Learned
- Backtracking
- Recursion
- 2D Arrays
- Constraint Checking
- Recursive Decision Making
- Base Cases

## Example

Input:
```
5 3 . . 7 . . . .
6 . . 1 9 5 . . .
. 9 8 . . . . 6 .
8 . . . 6 . . . 3
4 . . 8 . 3 . . 1
7 . . . 2 . . . 6
. 6 . . . . 2 8 .
. . . 4 1 9 . . 5
. . . . 8 . . 7 9
```
Output:
```
5 3 4 6 7 8 9 1 2
6 7 2 1 9 5 3 4 8
1 9 8 3 4 2 5 6 7
8 5 9 7 6 1 4 2 3
4 2 6 8 5 3 7 9 1
7 1 3 9 2 4 8 5 6
9 6 1 5 3 7 2 8 4
2 8 7 4 1 9 6 3 5
3 4 5 2 8 6 1 7 9
```


