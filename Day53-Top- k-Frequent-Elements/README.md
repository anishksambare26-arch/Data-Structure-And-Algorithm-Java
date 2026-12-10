# Day53-Top K Frequent Elements

## Problem
Given an integer array `nums` and an integer `k`, return the `k` most frequent elements.


## Approach
1. Use a `HashMap` to count the frequency of each element.
2. Create a `PriorityQueue` (Min-Heap) with a custom comparator based on frequency.
3. Add each unique element to the heap.
4. If the heap size exceeds `k`, remove the element with the lowest frequency.
5. Extract the remaining `k` elements into the result array.

## Concept Learned
- HashMap for frequency counting.
- PriorityQueue in Java.
- Min-Heap implementation.
- Custom Comparator.
- Maintaining a heap of size `k`.

**Example:**
```java
Input: nums = [1, 1, 1, 2, 2, 3], k = 2

Output: [2, 1]
```


