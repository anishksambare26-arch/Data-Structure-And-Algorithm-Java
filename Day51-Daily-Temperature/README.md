# Day51-Daily Temperatures

## Problem
Given an array of daily temperatures, return an array where each element represents how many days you have to wait until a warmer temperature. 

## Approach
- Used a **Monotonic Decreasing Stack** to solve the problem efficiently.
- Traversed the temperature array from right to left.
- Stored array indices in the stack instead of temperatures.
- Removed indices whose temperatures were less than or equal to the current temperature.
- If the stack was not empty, calculated the difference between the current index and the next warmer day's index.
- Pushed the current index into the stack.

## Concept Learned
- Monotonic Stack
- Next Greater Element pattern
- Stack operations (`push`, `pop`, `peek`)
- Traversing an array from right to left
- Optimizing nested loops using O(n) time complexity

## Example
Input:
```
temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
```
Output:
```
[1, 1, 4, 2, 1, 1, 0, 0]
```

