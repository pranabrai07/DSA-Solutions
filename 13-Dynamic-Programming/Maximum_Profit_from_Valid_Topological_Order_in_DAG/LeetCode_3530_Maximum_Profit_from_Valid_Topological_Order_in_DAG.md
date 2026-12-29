
# LeetCode 3530 - Maximum Profit from Valid Topological Order in DAG

**Difficulty:** Hard

**Topics:** Graph, Topological Sorting, Bitmask DP

**Problem Link:** https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/

## Problem Statement

Given a Directed Acyclic Graph (DAG) with n nodes,
an edge u -> v indicates that node u must be processed
before node v.

Each node has an associated score.

Assign every node a 1-based processing position
according to a valid topological ordering.

The profit is the sum of each node's score multiplied
by its processing position.

Find the maximum possible profit.

## Examples

### Example 1

**Input:**
```text
n = 2
edges = [[0,1]]
score = [2,3]
```

**Output:**
```text
8
```

**Explanation:**

The only valid ordering is [0,1].

Profit = 2*1 + 3*2 = 8.

### Example 2

**Input:**
```text
n = 3
edges = [[0,1],[0,2]]
score = [1,6,3]
```

**Output:**
```text
25
```

**Explanation:**

The optimal ordering is [0,2,1].

Profit = 1*1 + 3*2 + 6*3 = 25.

## Approach: Bitmask Dynamic Programming

1. Represent processed nodes using a bitmask.
2. Calculate prerequisite masks for every node.
3. Use a DP array to store maximum profit for each subset.
4. Select only nodes whose prerequisites are already processed.
5. Update the DP state using the next processing position.
6. Return the result for the mask containing all nodes.

## Java Solution

Refer to:
LeetCode_3530_Maximum_Profit_from_Valid_Topological_Order_in_DAG.java

## Complexity Analysis

- Time Complexity: O(n * 2^n + E)
- Space Complexity: O(2^n + n)

## Key Concepts Learned

- Directed Acyclic Graph
- Topological Ordering
- Bitmask
- Bitwise Operations
- Dynamic Programming
- Subset DP
