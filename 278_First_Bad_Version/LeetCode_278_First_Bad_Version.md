
# LeetCode 278 - First Bad Version

**Difficulty:** Easy

**Topics:** Binary Search

**Problem Link:** https://leetcode.com/problems/first-bad-version/

## Problem Statement

You are given n versions numbered from 1 to n.

A particular version is bad, and all versions after it
are also bad.

Implement a function to find the first bad version
using the minimum number of API calls.

The API `isBadVersion(version)` returns true if the
given version is bad and false otherwise.

## Examples

### Example 1

**Input:**
```text
n = 5, bad = 4
```

**Output:**
```text
4
```

**Explanation:**

- isBadVersion(3) returns false.
- isBadVersion(5) returns true.
- isBadVersion(4) returns true.

Therefore, version 4 is the first bad version.

### Example 2

**Input:**
```text
n = 1, bad = 1
```

**Output:**
```text
1
```

## Approach: Binary Search

1. Initialize left = 1 and right = n.
2. Calculate the middle version.
3. If the middle version is bad, search the left half.
4. Otherwise, search the right half.
5. Continue until left equals right.
6. Return left as the first bad version.

## Java Solution

Refer to `LeetCode_278_First_Bad_Version.java`.

## Complexity Analysis

- Time Complexity: O(log n)
- Space Complexity: O(1)

## Key Concepts Learned

- Binary Search
- Monotonic Functions
- Search Space Reduction
- Integer Overflow Prevention
- API Optimization
