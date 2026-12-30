
# LeetCode 2053 - Kth Distinct String in an Array

**Difficulty:** Easy

**Topics:** Array, HashMap, String

**Problem Link:** https://leetcode.com/problems/kth-distinct-string-in-an-array/

## Problem Statement

Given an array of strings `arr` and an integer `k`,
return the kth distinct string.

A distinct string is a string that appears exactly once
in the array.

The original array order must be maintained.

If fewer than k distinct strings exist, return an empty string.

## Examples

### Example 1

**Input:**
```text
arr = ["d","b","c","b","c","a"], k = 2
```

**Output:**
```text
"a"
```

### Example 2

**Input:**
```text
arr = ["aaa","aa","a"], k = 1
```

**Output:**
```text
"aaa"
```

### Example 3

**Input:**
```text
arr = ["a","b","a"], k = 3
```

**Output:**
```text
""
```

## Approach: HashMap + Traversal

1. Count the frequency of every string using HashMap.
2. Traverse the original array.
3. Identify strings with frequency equal to one.
4. Return the kth distinct string.
5. Return an empty string if fewer than k distinct strings exist.

## Java Solution

Refer to LeetCode_2053_Kth_Distinct_String_in_an_Array.java.

## Complexity Analysis

- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concepts Learned

- HashMap
- Frequency Counting
- String Processing
- Array Traversal
