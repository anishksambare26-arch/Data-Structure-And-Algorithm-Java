# Day52-Evaluate Reverse Polish Notation

## Problem
Evaluate an arithmetic expression given in Reverse Polish Notation (Postfix Expression) and return the final integer result.

## Approach
- Used a Stack to evaluate the expression.
- Traversed the tokens from left to right.
- If the token is a number, converted it into an integer and pushed it onto the stack.
- If the token is an operator:
  - Popped the second operand (`b`).
  - Popped the first operand (`a`).
  - Performed the required arithmetic operation.
  - Pushed the result back onto the stack.
- Finally, returned the remaining element from the stack.

## Concept Learned
- Stack (LIFO – Last In, First Out).
- Reverse Polish Notation (Postfix Expression).
- Expression evaluation using Stack.
- Importance of operand order in subtraction and division.
- Integer parsing using `Integer.parseInt()`.

## Example

Input 1:
```
["2", "1", "+", "3", "*"]
```
Output:
```
9
```
Input 2:
```
["4", "13", "5", "/", "+"]
```
Output:
```
6
```
