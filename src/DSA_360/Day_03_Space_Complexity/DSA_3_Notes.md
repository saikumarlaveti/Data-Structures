# DSA 3 – Space Complexity and Auxiliary Space

**Status:** Completed  
**Assessment score:** 5/5 (100%)  
**Practice:** 8/8 method-analysis questions correct  
**Coding exercise:** In-place array reversal  
**Syllabus duration:** 75 minutes

---

## 1. Topic Overview

Space complexity describes how an algorithm's memory requirement grows as input size grows.

- **Input space:** Memory occupied by data supplied to the algorithm.
- **Auxiliary space:** Additional memory used by the algorithm, excluding the input storage.

This session covers input vs auxiliary space, recursion stack, in-place algorithms, and time-space trade-offs.

## 2. Learning Objectives

By the end of this session, you should be able to:
1. Explain space complexity.
2. Distinguish input space from auxiliary space.
3. Analyze local variables and additional data structures.
4. Explain recursion stack memory.
5. Identify in-place algorithms.
6. Compare in-place and extra-array solutions.
7. Explain time-space trade-offs.
8. Analyze common Java methods.

## 3. Prerequisites

- Java variables, primitive types, arrays, loops, and methods.
- Basic recursion.
- Big O notation and the time-complexity concepts from DSA 2.

## 4. Detailed Explanation of Every Syllabus Subtopic

### 4.1 Space Complexity

Space complexity describes how memory requirements change as input size changes. Creating a second array of `n` elements requires O(n) auxiliary space. Using a fixed number of local variables generally requires O(1) auxiliary space.

### 4.2 Input Space vs Auxiliary Space

**Input space** is the memory used to hold data supplied to the algorithm. An input array containing `n` elements occupies O(n) space.

**Auxiliary space** is the extra memory used by the algorithm, excluding the input storage.

```java
public static int findSum(int[] numbers) {
    int sum = 0;

    for (int i = 0; i < numbers.length; i++) {
        sum += numbers[i];
    }

    return sum;
}
```

- `numbers` is the input array, so it is excluded from auxiliary space.
- `sum` and `i` are a fixed number of variables.
- Auxiliary space: **O(1)**.
- If counting the input array as well, total storage associated with input and these variables is O(n).

Always check whether a question asks for auxiliary space or total space.

### 4.3 Recursion Stack

Each active recursive method call needs a stack frame. It stores information needed for that call, such as parameters and local state.

```java
public static void countDown(int n) {
    if (n == 0) {
        return;
    }

    System.out.println(n);
    countDown(n - 1);
}
```

Calling `countDown(3)` creates this chain:

```text
countDown(3)
    |
countDown(2)
    |
countDown(1)
    |
countDown(0)  <- base case
```

At the deepest point there are four active calls. In general, the maximum depth is proportional to `n`; including the base case changes the count only by a constant. Each frame uses constant space, so auxiliary space is **O(n)**.

Important:
- A recursive method does not automatically use O(n) space.
- Analyze the maximum number of simultaneously active calls.
- A recursion that halves the problem size at each call may have O(log n) stack depth.
- A recursion that calls itself with `n - 1` typically has O(n) stack depth.

### 4.4 In-Place Algorithms

An in-place algorithm works within the original data structure and uses only a small, fixed amount of extra memory rather than another structure proportional to input size.

```java
public static void reverseArray(int[] arr) {
    int left = 0;
    int right = arr.length - 1;

    while (left < right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        left++;
        right--;
    }
}
```

The method changes the original array. It uses `left`, `right`, and `temp`, a fixed number of variables.

- Time complexity: O(n), because the pointers move inward across the array.
- Auxiliary space: **O(1)**.

The loop condition is `left < right`. When the pointers meet, the middle element of an odd-length array does not need to be swapped.

### 4.5 Time-Space Trade-offs

A time-space trade-off occurs when an algorithm uses more memory to reduce execution time, or saves memory while potentially doing more work.

Example:
- Searching an unsorted array linearly takes O(n) time per search and O(1) auxiliary space.
- Building a HashSet uses O(n) auxiliary space, after which lookup is average-case O(1).

The HashSet approach spends additional memory to make repeated lookups faster on average. Building the set also takes time, so consider the total workload and number of lookups.

## 5. Real-Time Examples

1. **Finding a sum:** Keep one running total instead of storing intermediate totals. O(1) auxiliary space.
2. **Reversing an array in-place:** Swap first and last values, then move inward. O(1) auxiliary space.
3. **Creating a reversed copy:** Allocate another array and fill it from the end of the input. O(n) auxiliary space.
4. **Repeated membership checks:** A HashSet uses O(n) extra memory to provide average O(1) membership checks after construction.
5. **Recursive processing:** Each active recursive call consumes stack memory; maximum call depth determines stack-space growth.

## 6. Visual Diagrams

### Input space and auxiliary space

```text
Input supplied to method
+---------------------------+
| Input array: n elements   |  <- input space: O(n)
+---------------------------+

Additional working memory
+---------------------------+
| sum                       |
| i                         |  <- auxiliary space: O(1)
+---------------------------+
```

### Recursive call stack

```text
Top of stack
+------------------+
| countDown(0)     |
+------------------+
| countDown(1)     |
+------------------+
| countDown(2)     |
+------------------+
| countDown(3)     |
+------------------+
Bottom of stack
```

### Two-pointer reversal

```text
Before:
left                         right
  |                            |
 [10] [20] [30] [40] [50]

After first swap:
 [50] [20] [30] [40] [10]
       |              |
      left           right

After second swap:
 [50] [40] [30] [20] [10]
             ^
       pointers meet
```

## 7. Java Implementation

### A. Constant auxiliary space: sum

```java
public static int calculateSum(int[] arr) {
    int sum = 0;
    for (int i = 0; i < arr.length; i++) {
        sum += arr[i];
    }
    return sum;
}
```

### B. Linear auxiliary space: copy an array

```java
public static int[] createCopy(int[] arr) {
    int[] copy = new int[arr.length];
    for (int i = 0; i < arr.length; i++) {
        copy[i] = arr[i];
    }
    return copy;
}
```

### C. Linear auxiliary space: recursion

```java
public static int factorial(int n) {
    if (n <= 1) {
        return 1;
    }
    return n * factorial(n - 1);
}
```

For non-negative `n`, recursion depth grows linearly with `n`, so call-stack auxiliary space is O(n).

### D. In-place array reversal

```java
public static void reverseArray(int[] arr) {
    int left = 0;
    int right = arr.length - 1;

    while (left < right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
    }
}
```

### E. Reversal using an extra array

```java
public static int[] reverseUsingExtraArray(int[] arr) {
    int[] reversed = new int[arr.length];
    for (int i = 0; i < arr.length; i++) {
        reversed[i] = arr[arr.length - 1 - i];
    }
    return reversed;
}
```

## 8. Code Explanation

For in-place reversal:

- `int left = 0;` starts a pointer at the first index.
- `int right = arr.length - 1;` starts another pointer at the final index.
- `while (left < right)` continues until the pointers meet or cross.
- `temp` temporarily stores the left value so it is not overwritten.
- Assign the right value to the left position, then put `temp` in the right position.
- Increment `left` and decrement `right` to move inward.

For an empty array, `right` is `-1` and the loop is skipped safely. The algorithm creates no second array.

## 9. Dry Run

Input: `int[] arr = {5, 10, 15, 20, 25};`

| Iteration | left | right | Array after swap |
|---|---:|---:|---|
| Start | 0 | 4 | [5, 10, 15, 20, 25] |
| 1 | 0 | 4 | [25, 10, 15, 20, 5] |
| 2 | 1 | 3 | [25, 20, 15, 10, 5] |
| Stop | 2 | 2 | [25, 20, 15, 10, 5] |

Expected result: `[25, 20, 15, 10, 5]`.

## 10. Time and Space Complexity

| Method | Time complexity | Auxiliary space | Reason |
|---|---:|---:|---|
| Sum of array | O(n) | O(1) | Fixed variables |
| Copy array | O(n) | O(n) | Additional array |
| Find maximum | O(n) | O(1) | Fixed variables |
| Factorial recursion | O(n) | O(n) | Linear recursion depth |
| Print all pairs | O(n²) | O(1) | Two fixed loop variables |
| Double values in original array | O(n) | O(1) | Modifies input directly |
| Recursive print from n to 1 | O(n) | O(n) | Linear call-stack depth |
| Create squares array | O(n) | O(n) | Result array |
| Reverse in-place | O(n) | O(1) | Fixed number of variables |
| Reverse into new array | O(n) | O(n) | New array has n elements |

**Remember:** Nested loops can produce O(n²) time while still using O(1) auxiliary space. Time and space complexity measure different things.

## 11. Common Mistakes

1. Counting the input array as auxiliary space. Exclude supplied input when asked for auxiliary space.
2. Assuming nested loops mean O(n²) space. They may increase time, not memory.
3. Ignoring recursion stack space.
4. Assuming every recursive method uses O(n) space. Analyze maximum depth.
5. Creating an extra array accidentally. An array of `n` elements adds O(n) auxiliary space.
6. Swapping only when one value is smaller. Reversal must swap regardless of values.
7. Forgetting to move pointers, which can cause an infinite loop.
8. Using `left <= right` unnecessarily. `left < right` is enough; the middle item does not need a self-swap.
9. Confusing total space with auxiliary space.

## 12. Edge Cases

For in-place reversal:
- **Empty array:** `right` is `-1`; the loop is skipped.
- **One element:** No swap is needed.
- **Two elements:** Exactly one swap occurs.
- **Odd length:** Pointers meet at the middle element.
- **Even length:** Pointers cross after all pairs are swapped.
- **Duplicate values:** Reversal still works.
- **Negative values:** Reversal still works; it does not depend on numeric ordering.

For factorial recursion, this example treats `n <= 1` as the base case. Production code should validate the intended input domain and consider integer overflow for larger values.

## 13. Problem-Solving Patterns

1. **Fixed variables:** A fixed number of variables, independent of input size, gives O(1) auxiliary space.
2. **Additional collection:** An array, list, set, or map that grows with `n` commonly adds O(n) auxiliary space.
3. **Recursion depth:** Estimate the maximum simultaneously active calls. With constant memory per frame, stack space is proportional to maximum depth.
4. **Two pointers:** Reversing an array in-place uses O(1) auxiliary space.
5. **Time-space trade-off:** Consider whether preprocessing into a HashSet is worth the additional memory for repeated lookups.

## 14. Practice Problems from the Session

### Eight method-analysis questions

| No. | Method | Auxiliary space | Key reason |
|---:|---|---:|---|
| 1 | `calculateSum(int[] arr)` | O(1) | Fixed variables |
| 2 | `createCopy(int[] arr)` | O(n) | Creates a copy array |
| 3 | `findMaximum(int[] arr)` | O(1) | Fixed variables |
| 4 | `factorial(int n)` | O(n) | Recursive call stack |
| 5 | `printPairs(int[] arr)` | O(1) | Two fixed loop variables |
| 6 | `doubleArray(int[] arr)` | O(1) | Modifies original array |
| 7 | `printNumbers(int n)` | O(n) | Linear recursion depth |
| 8 | `createSquares(int[] arr)` | O(n) | Creates a result array |

### Coding exercise

Implement `reverseArray` using two pointers. The submitted attempt used `if (arr[left] < arr[right])`, which could prevent pointer movement and cause an infinite loop. The corrected implementation swaps unconditionally inside `while (left < right)`.

## 15. Interview Questions and Answers

**Q1. What is space complexity?**  
It describes how an algorithm's memory requirement grows with input size.

**Q2. What is auxiliary space?**  
It is the extra memory used by an algorithm, excluding input storage.

**Q3. Difference between input space and auxiliary space?**  
Input space stores supplied data. Auxiliary space is additional working memory.

**Q4. Why does recursion use extra space?**  
Each active recursive call needs a stack frame containing information required to resume that call.

**Q5. What is the auxiliary space of recursion with maximum depth n and constant work per frame?**  
O(n), because there can be O(n) active stack frames.

**Q6. What is an in-place algorithm?**  
An algorithm that works on the original data structure using only a small, fixed amount of extra memory rather than an additional structure proportional to input size.

**Q7. Auxiliary space of reversing an array with two pointers?**  
O(1), because only a fixed number of variables are used.

**Q8. Auxiliary space of reversing an array into a new array?**  
O(n), because the new array stores n elements.

**Q9. Do nested loops always mean O(n²) space?**  
No. They may mean O(n²) time, but with a fixed number of variables, auxiliary space can remain O(1).

**Q10. What is a time-space trade-off?**  
A design choice in which additional memory is used to reduce execution time, or memory is saved at the cost of additional work.

**Q11. Why use a HashSet for repeated lookups?**  
It uses additional memory, commonly O(n) for n stored elements, to provide average O(1) membership lookup after construction.

**Q12. Why use `left < right` in array reversal?**  
When the pointers meet, the middle element does not need to be swapped with itself.

## 16. Revision Summary

- Space complexity measures memory growth as input grows.
- Input space is memory occupied by supplied input.
- Auxiliary space is additional working memory, excluding input storage.
- A fixed number of extra variables gives O(1) auxiliary space.
- An additional array of n elements gives O(n) auxiliary space.
- Recursion uses call-stack memory; maximum active depth matters.
- In-place reversal uses two pointers and O(1) auxiliary space.
- Reversal into a new array uses O(n) auxiliary space.
- Nested loops do not automatically increase auxiliary space.
- A HashSet can trade O(n) memory for average O(1) lookup.

## 17. Self-Assessment

**Session results:**
- Eight method-analysis questions: **8/8 correct**.
- Final assessment: **5/5 correct (100%)**.
- In-place reversal coding exercise: completed; one conditional-swap bug was identified and corrected.
- Final pointer-condition check: answered correctly.

**Checklist:**
- [x] Explain input space and auxiliary space.
- [x] Analyze methods using O(1) auxiliary space.
- [x] Identify additional arrays using O(n) auxiliary space.
- [x] Explain recursion stack space.
- [x] Recognize in-place algorithms.
- [x] Explain time-space trade-offs.
- [x] Analyze eight Java methods.
- [x] Compare in-place and extra-array reversal.
- [x] Complete the final assessment.

## 18. Further Learning

For each new Java method, ask:
1. What memory belongs to the input?
2. What additional variables or data structures are created?
3. Can an additional structure grow with `n`?
4. If recursion is used, what is the maximum active call depth?
5. Am I analyzing auxiliary space or total space?

**Next timetable session:** DSA 4 – Complexity Rules and Loop Analysis. Follow the timetable sequence and begin it as a separate session.
