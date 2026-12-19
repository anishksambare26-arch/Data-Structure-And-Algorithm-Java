# Day62-Rat in a Maze 

## Problem
Given an `N × N` maze represented by a 2D matrix, find all possible paths for a rat to move from the starting cell `(0, 0)` to the destination cell `(N-1, N-1)`.

## Approach
1. Start from the top-left cell `(0, 0)`.
2. Check whether the current cell is the destination. If yes, add the current path to the answer.
3. Mark the current cell as visited.
4. Explore all four directions in the order D, L, R, U.
5. Before moving, use the `isSafe()` method to check whether the next cell is inside the maze, open, and not visited.
6. After exploring all possible directions, unmark the current cell to allow other paths to use it.

## Concept Learned
- Depth First Search (DFS)
- Recursion
- Backtracking
- 2D Arrays
- Visited Matrix
- Directional Traversal
- Boundary Checking
- String Building

## Example
Input:
```
int[][] maze = {
    {1, 0, 0, 0},
    {1, 1, 0, 1},
    {1, 1, 0, 0},
    {0, 1, 1, 1}
};
```

Output:
```text
[DDRDRR, DRDDRR]
```
