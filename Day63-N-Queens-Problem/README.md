# Day63- N-Queens Problem 

## Problem
The N-Queens problem is to place `N` queens on an `N × N` chessboard such that no two queens attack each other.

## Approach
1. Initialize an `N × N` chessboard with `.` representing empty cells.
2. Start placing queens from the first row.
3. Try placing a queen in every column of the current row.
4. If the position is safe, place the queen and recursively move to the next row.
5. If the placement leads to an invalid arrangement, remove the queen and try another position.
6. When all `N` queens are placed, save the board as a valid solution.

## Concept Learned
- Backtracking
- Depth First Search (DFS)
- Recursion
- 2D Arrays
- Constraint Checking

## Example
Input:
```
n = 4;
```

Output:
```
Total Solutions: 2

.Q..
...Q
Q...
..Q.

..Q.
Q...
...Q
.Q..
```

