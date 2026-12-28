
# LeetCode 6 - Zigzag Conversion

**Difficulty:** Medium

**Topics:** String, Simulation

**Problem Link:** https://leetcode.com/problems/zigzag-conversion/

## Problem Statement

Given a string `s` and an integer `numRows`, arrange the
characters in a zigzag pattern across the specified number
of rows.

After arranging the characters, read the pattern row by
row and return the resulting string.

## Examples

### Example 1

**Input:**
```text
s = "PAYPALISHIRING", numRows = 3
```

**Output:**
```text
"PAHNAPLSIIGYIR"
```

### Example 2

**Input:**
```text
s = "PAYPALISHIRING", numRows = 4
```

**Output:**
```text
"PINALSIGYAHRPI"
```

### Example 3

**Input:**
```text
s = "A", numRows = 1
```

**Output:**
```text
"A"
```

## Approach: Row Simulation

1. Create a StringBuilder for each row.
2. Traverse the string character by character.
3. Append each character to the current row.
4. Move downward until reaching the last row.
5. Change direction and move upward.
6. Repeat until all characters are processed.
7. Combine all rows to obtain the final string.

## Java Solution

Refer to `LeetCode_6_Zigzag_Conversion.java`.

## Complexity Analysis

- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concepts Learned

- StringBuilder
- String Manipulation
- Simulation
- Direction Control
- Boundary Conditions
