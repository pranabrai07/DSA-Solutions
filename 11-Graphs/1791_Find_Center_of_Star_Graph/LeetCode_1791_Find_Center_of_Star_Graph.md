
# LeetCode 1791 - Find Center of Star Graph

**Difficulty:** Easy

**Topics:** Graph, Undirected Graph

**Problem Link:** https://leetcode.com/problems/find-center-of-star-graph/

## Problem Statement

You are given an undirected star graph consisting of n nodes
labeled from 1 to n.

A star graph has one center node connected to every other node.

Given a 2D integer array `edges`, return the center node
of the star graph.

## Examples

### Example 1

**Input:**
```text
edges = [[1,2],[2,3],[4,2]]
```

**Output:**
```text
2
```

**Explanation:**

Node 2 is connected to every other node, so it is the center.

### Example 2

**Input:**
```text
edges = [[1,2],[5,1],[1,3],[1,4]]
```

**Output:**
```text
1
```

**Explanation:**

Node 1 is connected to every other node, so it is the center.

## Approach: Compare First Two Edges

1. Check the first two edges.
2. Find the common node between them.
3. Return the common node because it must be the center
   of the star graph.

## Java Solution

Refer to `LeetCode_1791_Find_Center_of_Star_Graph.java`.

## Complexity Analysis

- **Time Complexity:** O(1)
- **Space Complexity:** O(1)

Only the first two edges are checked.

## Key Concepts Learned

- Undirected Graph
- Star Graph
- Edge Representation
- Common Node Identification
