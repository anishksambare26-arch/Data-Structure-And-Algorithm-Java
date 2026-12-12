# Day55-LRU Cache Design 

## Problem
When the cache reaches its capacity, it must remove the least recently used key before inserting a new one.

## Approach
Used a combination of **HashMap and Doubly Linked List** to achieve O(1) time complexity.

## Concept Learned
- Least Recently Used (LRU) Cache
- HashMap and Doubly Linked List combination
- Dummy Head and Tail Nodes
- Most Recently Used (MRU) and Least Recently Used (LRU)
- Efficient insertion and deletion in a Doubly Linked List


## Example

Input:
```
LRUCache cache = new LRUCache(2);

cache.put(1, 1);
cache.put(2, 2);
cache.get(1);
cache.put(3, 3);
cache.get(2);
cache.put(4, 4);
cache.get(1);
cache.get(3);
cache.get(4);
```

Output:
```
1
-1
-1
3
4
```

