# Day54-Sliding Window Maximum

## Problem
Given an integer array `nums` and an integer `k`, find the maximum element in every contiguous sliding window of size `k`.

## Approach
Used a **Monotonic Deque (Double-Ended Queue)** to efficiently find the maximum element in each sliding window.

## Concept Learned
- Sliding Window Technique
- Monotonic Deque
- ArrayDeque in Java
- Removing expired indices
- Maintaining elements in decreasing order
- Optimizing brute force using a deque

**Example:**
```java
Input:
nums = [1, 3, -1, -3, 5, 3, 6, 7]
k = 3

Output:
[3, 3, 5, 5, 6, 7]
```
