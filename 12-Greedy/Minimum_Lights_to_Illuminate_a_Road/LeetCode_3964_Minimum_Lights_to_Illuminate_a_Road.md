
# LeetCode 3964 - Minimum Lights to Illuminate a Road

**Difficulty:** Medium

**Topics:** Greedy, Arrays, Difference Array

**Problem Link:** https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/

## Problem Statement

Given an integer array `lights` representing positions on a road, each existing bulb illuminates a range of positions based on its value.

- If `lights[i] > 0`, the bulb at position `i` illuminates from `max(0, i - lights[i])` to `min(n - 1, i + lights[i])`.
- If `lights[i] == 0`, there is no working bulb at that position.
- An additional bulb can be installed at any position and illuminates the position itself and its immediate neighbours.

Find the minimum number of additional bulbs required to illuminate the entire road.

## Examples

### Example 1

**Input:**
```text
lights = [0, 0, 0, 0]
```

**Output:**
```text
2
```

**Explanation:**

Install additional bulbs at positions 1 and 3.
All positions become illuminated.

### Example 2

**Input:**
```text
lights = [0, 0, 0, 2, 0]
```

**Output:**
```text
1
```

**Explanation:**

The existing bulb at position 3 illuminates positions 1 to 4.
Install one additional bulb at position 1 to illuminate position 0.

## Approach: Greedy + Difference Array

1. Use a difference array to record the coverage of existing bulbs.
2. Traverse the road while maintaining the active coverage.
3. Whenever an uncovered position is found, install an additional bulb at the optimal position.
4. Update the coverage and continue until the entire road is illuminated.

## Java Solution

See the corresponding `.java` file in this folder.

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

## Key Concepts Learned

- Greedy Algorithm
- Difference Array
- Range Updates
- Interval Coverage
