# Sliding Window --- Completed Topics

## Learning Progress

This document summarizes the Sliding Window topics completed so far,
including the key ideas, problem-solving patterns, Java implementations,
and interview questions.

------------------------------------------------------------------------

## 1. Sliding Window Overview

Sliding Window is an algorithmic technique used to process a
**contiguous part** of an array or string.

Instead of recalculating information for every possible subarray or
substring, we maintain a window and move its boundaries as needed.

### When to consider Sliding Window

Look for problems involving: - Arrays or strings - Contiguous or
consecutive elements - Subarrays or substrings - Maximum, minimum,
longest, shortest, or average values

Not every contiguous-range problem can be solved with Sliding Window.
The required condition and input properties matter.

### Two common types

  -----------------------------------------------------------------------
  Type                    Description             Example
  ----------------------- ----------------------- -----------------------
  Fixed-size window       Window size remains     Maximum sum of `k`
                          constant                consecutive elements

  Variable-size window    Window expands or       Minimum-length subarray
                          shrinks based on a      with sum at least a
                          condition               target
  -----------------------------------------------------------------------

------------------------------------------------------------------------

## 2. Fixed-size Sliding Window

### Core idea

When the window size is fixed at `k`: 1. Calculate the first window. 2.
Move the window one position to the right. 3. Remove the element leaving
the window. 4. Add the new element entering the window. 5. Update the
required result.

For a running sum:

``` java
sum = sum - arr[left] + arr[right];
```

The exact pointer implementation depends on the problem.

### Problems completed

#### A. Maximum Sum of K Consecutive Elements

**Task:** Find the largest sum among all contiguous subarrays of size
`k`.

**Approach:** Calculate the first `k` elements, then slide the window by
subtracting the outgoing element and adding the incoming element.

#### B. Average of All Subarrays of Size K

**Task:** Calculate the average of every contiguous subarray of size
`k`.

**Approach:** Maintain the window sum using the fixed-size
sliding-window update, then divide each sum by `k`.

#### C. First Negative Number in Every Window of Size K

**Task:** Find the first negative number in each window of size `k`.

**Approach:** Use a queue to keep track of the indexes of negative
numbers. Remove indexes that are outside the current window. The first
valid index in the queue identifies the first negative number.

#### D. Maximum of All Subarrays of Size K

**Task:** Find the maximum element in every contiguous window of size
`k`.

**Approach:** Use a deque of indexes. Keep indexes in decreasing order
of their corresponding values, and remove indexes that leave the window.
The front of the deque gives the maximum.

------------------------------------------------------------------------

## 3. Variable-size Sliding Window

### Core idea

A variable-size window changes its length according to a condition.

A common pattern is: 1. Expand the window by moving `right`. 2. Update
the information maintained for the window. 3. If the window violates a
condition, shrink it by moving `left`. 4. Update the answer whenever the
window is valid.

The exact rule depends on whether the problem asks for a shortest or
longest window and on the condition being maintained.

------------------------------------------------------------------------

## 4. Minimum Size Subarray Sum

### Problem

Given an array of **positive integers** and a target value, return the
minimum length of a contiguous subarray whose sum is greater than or
equal to the target.

Return `0` if no such subarray exists.

**Example:**

``` java
int[] arr = {2, 3, 1, 2, 4, 3};
int target = 7;
```

A shortest valid subarray is `[4, 3]`.

**Output:**

``` text
2
```

### Approach

-   Add `arr[right]` to the running sum.
-   While the sum is at least the target:
    -   Calculate the current window length.
    -   Update the minimum length.
    -   Subtract `arr[left]` from the sum.
    -   Move `left` forward.
-   Return `0` if no valid window was found.

### Java solution

``` java
public static int minSubArrayLen(int target, int[] arr) {
    int left = 0;
    int sum = 0;
    int minLength = Integer.MAX_VALUE;

    for (int right = 0; right < arr.length; right++) {
        sum += arr[right];

        while (sum >= target) {
            int currentLength = right - left + 1;
            minLength = Math.min(minLength, currentLength);

            sum -= arr[left];
            left++;
        }
    }

    return minLength == Integer.MAX_VALUE ? 0 : minLength;
}
```

### Important points

-   Use `while (sum >= target)`, not `while (sum > target)`, because a
    sum equal to the target is valid.
-   Use `Math.min()` because the goal is the shortest valid subarray.
-   `right - left + 1` calculates the window length.
-   This expand-and-shrink approach relies on all array values being
    positive. With negative values, expanding the window does not
    necessarily increase the sum, so this simple pattern is not
    generally valid.

**Complexity:** - Time: `O(n)` --- both pointers move forward and each
element is processed a limited number of times. - Extra space: `O(1)`.

------------------------------------------------------------------------

## 5. Longest Substring Without Repeating Characters

### Problem

Given a string, find the length of the longest contiguous substring that
contains no repeated characters.

Return the length, not the substring itself.

**Examples:**

  Input          Example of a longest valid substring     Output
  -------------- -------------------------------------- --------
  `"abcabcbb"`   `"abc"`                                       3
  `"bbbbb"`      `"b"`                                         1
  `"pwwkew"`     `"wke"` or `"kew"`                            3
  `"abcdef"`     `"abcdef"`                                    6
  `""`           Empty substring                               0

### Important definition

A **substring** is a continuous sequence of characters from the original
string.

For example, `"bca"` is a substring of `"abca"`, but `"ac"` is not
because those characters are not next to each other in the original
string.

### Approach: Variable-size window + HashSet

Maintain: - `left`: start of the current window. - `right`: end of the
current window. - `HashSet<Character>`: characters currently in the
window. - `maxLength`: longest valid window length found so far.

For each character at `right`: 1. While the set already contains the
current character, remove the character at `left` and move `left`
forward. 2. Add the current character to the set. 3. Update `maxLength`
using the set size.

### Java solution

``` java
import java.util.HashSet;

public static int lengthOfLongestSubstring(String word) {
    HashSet<Character> set = new HashSet<>();

    int left = 0;
    int maxLength = 0;

    for (int right = 0; right < word.length(); right++) {
        while (set.contains(word.charAt(right))) {
            set.remove(word.charAt(left));
            left++;
        }

        set.add(word.charAt(right));
        maxLength = Math.max(maxLength, set.size());
    }

    return maxLength;
}
```

### Why use `while` instead of `if`?

A duplicate may not be removed after deleting just one character.

Example: `"abcb"`

Before processing the final `b`, the window is `"abc"` and the set
contains `{a, b, c}`.

-   Remove `a`; the old `b` is still in the set.
-   Remove the old `b`; now the duplicate is gone.
-   Add the new `b`; the valid window is `"cb"`.

The `while` loop keeps shrinking until the current character is no
longer in the set.

### Complexity

-   Time: `O(n)` --- each character is added to and removed from the set
    at most once.
-   Space: `O(min(n, C))`, where `C` is the size of the character set.

------------------------------------------------------------------------

## 6. Key Java methods and expressions

  -----------------------------------------------------------------------
  Code                                Meaning
  ----------------------------------- -----------------------------------
  `set.add(ch)`                       Add a character to the set

  `set.contains(ch)`                  Check whether a character exists

  `set.remove(ch)`                    Remove a character

  `Math.min(a, b)`                    Return the smaller value

  `Math.max(a, b)`                    Return the larger value

  `right - left + 1`                  Calculate the current window length

  `Integer.MAX_VALUE`                 Largest possible `int` value;
                                      useful for initializing a minimum
  -----------------------------------------------------------------------

------------------------------------------------------------------------

## 7. Quick Pattern Comparison

  -----------------------------------------------------------------------
  Problem           Window type       Data structure    Goal
  ----------------- ----------------- ----------------- -----------------
  Maximum Sum of K  Fixed             Running sum       Maximum sum
  Consecutive                                           
  Elements                                              

  Average of All    Fixed             Running sum       Average per
  Subarrays of Size                                     window
  K                                                     

  First Negative in Fixed             Queue             First negative
  Every Window                                          

  Maximum in Every  Fixed             Deque             Maximum per
  Window                                                window

  Minimum Size      Variable          Running sum       Minimum valid
  Subarray Sum                                          length

  Longest Substring Variable          HashSet           Maximum valid
  Without Repeating                                     length
  Characters                                            
  -----------------------------------------------------------------------

### Important distinction

For the two variable-size problems completed:

-   **Minimum Size Subarray Sum:** When the sum is valid, record the
    length and shrink the window to search for a shorter answer.
-   **Longest Substring Without Repeating Characters:** When a duplicate
    appears, shrink the window until it becomes valid, then update the
    maximum length.

Do not memorize one shrink rule for every Sliding Window problem.
Understand the condition that makes each window valid.

------------------------------------------------------------------------

## 8. Interview Questions and Answers

### Q1. What is the Sliding Window technique?

**Answer:** Sliding Window is a technique for processing contiguous
portions of an array or string by maintaining a window and moving its
boundaries instead of recalculating each range from scratch.

### Q2. What is the difference between fixed-size and variable-size Sliding Window?

**Answer:** A fixed-size window always contains a set number of
elements. A variable-size window grows or shrinks based on a condition.

### Q3. What does `right - left + 1` represent?

**Answer:** It calculates the number of elements or characters between
the two inclusive window boundaries.

### Q4. Why is `while` used in Minimum Size Subarray Sum?

**Answer:** Once the sum reaches the target, we repeatedly shrink the
window while it remains valid. This helps find the minimum possible
length.

### Q5. Why does the simple Minimum Size Subarray Sum approach require positive numbers?

**Answer:** With positive numbers, expanding the window cannot decrease
the sum, and shrinking it cannot increase the sum. Negative numbers
break this predictable behavior.

### Q6. Why is a HashSet used in Longest Substring Without Repeating Characters?

**Answer:** A HashSet stores the characters in the current window and
provides an efficient way to check whether a character is already
present.

### Q7. Why does Longest Substring Without Repeating Characters use `while` instead of `if`?

**Answer:** More than one character may need to be removed from the left
before the duplicate character is removed from the window.

### Q8. Why do we use `Math.min()` in Minimum Size Subarray Sum?

**Answer:** The problem asks for the shortest valid subarray, so we keep
the smaller of the current minimum and the new valid window length.

### Q9. Why do we use `Math.max()` in Longest Substring Without Repeating Characters?

**Answer:** The problem asks for the longest valid substring, so we keep
the larger of the current maximum and the current valid window length.

### Q10. Why can these Sliding Window solutions run in `O(n)` time even with a nested `while` loop?

**Answer:** Each pointer moves only forward. Across the whole algorithm,
each element enters and leaves the window at most once, so the total
pointer movement is linear.

------------------------------------------------------------------------

## 9. Completed Learning Checklist

-   [x] Understand the Sliding Window concept.
-   [x] Understand fixed-size Sliding Window.
-   [x] Solve Maximum Sum of K Consecutive Elements.
-   [x] Solve Average of All Subarrays of Size K.
-   [x] Solve First Negative Number in Every Window of Size K.
-   [x] Solve Maximum of All Subarrays of Size K.
-   [x] Understand variable-size Sliding Window.
-   [x] Solve Minimum Size Subarray Sum.
-   [x] Solve Longest Substring Without Repeating Characters.
-   [ ] Practise more independent dry runs.
-   [ ] Learn Longest Substring with At Most K Distinct Characters.

------------------------------------------------------------------------

## 10. Next Topic

**Longest Substring with At Most K Distinct Characters**

This problem builds on the variable-size Sliding Window pattern. It
introduces a `HashMap` to track character frequencies and the number of
distinct characters in the current window.

Example:

``` text
Input:  word = "eceba", k = 2
Output: 3
Explanation: "ece" is the longest substring with at most 2 distinct characters.
```

Continue to the next topic only after you are comfortable explaining how
`left`, `right`, and the HashSet work in the previous problem.
