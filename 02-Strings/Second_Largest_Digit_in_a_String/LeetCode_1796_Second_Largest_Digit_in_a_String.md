
# LeetCode 1796 - Second Largest Digit in a String

**Difficulty:** Easy

**Topics:** String, Traversal

**Problem Link:** https://leetcode.com/problems/second-largest-digit-in-a-string/

## Problem Statement

Given an alphanumeric string `s`, return the second
largest unique numerical digit appearing in the string.

If a second largest digit does not exist, return -1.

## Examples

### Example 1

**Input:**
```text
s = "dfa12321afd"
```

**Output:**
```text
2
```

**Explanation:**

The unique digits are [1, 2, 3].
The second largest digit is 2.

### Example 2

**Input:**
```text
s = "abc1111"
```

**Output:**
```text
-1
```

**Explanation:**

Only one unique digit exists, so there is no second
largest digit.

## Approach: Single Traversal

1. Initialize largest and secondLargest to -1.
2. Traverse the string character by character.
3. Check whether the current character is a digit.
4. Convert the character into an integer.
5. Update largest and secondLargest accordingly.
6. Return secondLargest.

## Java Solution

Refer to `LeetCode_1796_Second_Largest_Digit_in_a_String.java`.

## Complexity Analysis

- Time Complexity: O(n)
- Space Complexity: O(1)

## Key Concepts Learned

- String Traversal
- Character.isDigit()
- Character to Integer Conversion
- Finding Second Largest
- Duplicate Handling
