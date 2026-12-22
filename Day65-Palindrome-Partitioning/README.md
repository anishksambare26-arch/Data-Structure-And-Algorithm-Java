# Day65-Palindrome Partitioning

## Problem
Given a string `s`, partition it into all possible substrings such that every substring is a palindrome.

## Approach
1. Start from index `0` of the string.
2. Use a loop to try every possible substring starting from the current index.
3. Check whether the substring is a palindrome using the `isPalindrome()` method.
4. If it is a palindrome:
   - Add it to the current partition.
   - Remove the last added substring (backtrack).
5. When the starting index reaches the end of the string, add a copy of the current partition to the result.

## Concept Learned
- Backtracking (Choose, Explore, Un-choose).
- Recursion and recursive tree exploration.
- String manipulation using `substring()`.
- Two-pointer technique to check palindromes.
- Generating all possible valid partitions.
- Base cases in recursion.

Example:
Input:
```
s = "aab";
```
Output:
```
[[a, a, b], [aa, b]]
```
