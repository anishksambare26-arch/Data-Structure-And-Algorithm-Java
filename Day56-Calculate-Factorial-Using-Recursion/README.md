# Day56-Factorial Using Recursion

## Problem
Write a Java program to calculate the factorial of a given non-negative integer using recursion.

## Approach
- Create a recursive method called `factorial()`.
- Set the base case: if `n` is `0` or `1`, return `1`.
- Otherwise, multiply `n` by the factorial of `n - 1`.
- Continue until the base case is reached.
- Return the final result.

## Concept Learned
- Recursion in Java
- Base Case and Recursive Case
- Function Calling Itself
- Call Stack


## Example
Input:
```text
n = 5
```

Output:
```
Factorial of 5 is: 120
Factorial of 0 is: 1
Factorial of 6 is: 720
```

