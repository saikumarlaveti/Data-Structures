# DSA 4 – Complexity Rules and Loop Analysis

**Status:** Completed  
**Difficulty:** Beginner  
**Planned duration:** 90 minutes  
**Focus:** Analyze Java loops and simplify time-complexity expressions.

---

## 1. Topic Overview

This session develops the ability to analyze Java code by counting how often statements execute as input size grows. It covers complexity rules, sequential loops, nested loops, halving/doubling loops, dominant terms, and dropping constants and non-dominant terms.

## 2. Learning Objectives

By the end of this session, you should be able to:
- Recognize constant-time statements.
- Analyze single, sequential, and nested loops.
- Distinguish input-dependent loop bounds from fixed bounds.
- Recognize halving and doubling loops as logarithmic patterns.
- Analyze variable-bound inner loops.
- Add sequential costs and simplify Big O expressions.
- Identify the dominant term and explain a Java method's time complexity.

## 3. Prerequisites

- Big O notation and common growth rates.
- The difference between time and space complexity.
- Java variables, `for` loops, and `while` loops.
- Basic arithmetic and summation.

## 4. Detailed Explanation of Every Syllabus Subtopic

### 4.1 Complexity Rules

**Fixed number of operations: O(1).**

```java
int a = 10;
int b = 20;
int sum = a + b;
System.out.println(sum);
```

The number of operations does not depend on `n`, so the complexity is O(1).

**One loop that runs `n` times: O(n).**

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}
```

The loop executes `n` times, so its complexity is O(n).

**Two full nested loops that each run `n` times: O(n²).**

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + " " + j);
    }
}
```

The inner loop runs `n` times for each of the `n` outer-loop iterations: `n × n = n²`.

Three full nested loops, each running `n` times, give O(n³).

### 4.2 Sequential vs. Nested Loops

**Sequential loops** run one after another. Add their costs.

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}

for (int j = 0; j < n; j++) {
    System.out.println(j);
}
```

The costs are O(n) and O(n). Therefore `T(n) = n + n = 2n`, which simplifies to **O(n)**.

If the second loop runs `n²` times, `T(n) = n + n²`, which simplifies to **O(n²)**.

**Nested loops** have one loop inside another. Count how many times the inner work executes across all outer iterations.

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + " " + j);
    }
}
```

Total executions are `n × n = n²`, so the complexity is **O(n²)**.

A nested loop does not automatically mean O(n²). For example:

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < 5; j++) {
        System.out.println(i + " " + j);
    }
}
```

The inner loop always runs five times. Total executions are `5n`, so the complexity is **O(n)**.

### 4.3 Nested Loops with a Variable Inner Bound

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < i; j++) {
        System.out.println(i + " " + j);
    }
}
```

For `n = 5`:

| `i` | Inner-loop executions |
|---:|---:|
| 0 | 0 |
| 1 | 1 |
| 2 | 2 |
| 3 | 3 |
| 4 | 4 |
| **Total** | **10** |

The total is `0 + 1 + 2 + ... + (n - 1)`. Using the arithmetic-series formula:

`T(n) = n(n - 1) / 2`

After dropping constants and lower-order terms, the complexity is **O(n²)**.

### 4.4 Halving and Doubling Loops

A loop is logarithmic when its control variable repeatedly changes by a constant factor, such as dividing by 2 or multiplying by 2.

**Halving loop:**

```java
int i = n;
while (i > 1) {
    System.out.println(i);
    i = i / 2;
}
```

For `n = 16`, the values are `16 → 8 → 4 → 2 → 1`. The loop executes four times, so its complexity is **O(log n)**.

**Doubling loop:**

```java
int i = 1;
while (i < n) {
    System.out.println(i);
    i = i * 2;
}
```

The values grow as `1 → 2 → 4 → 8 → 16 → ...`. The number of iterations grows logarithmically, so the complexity is **O(log n)**.

Multiplying by another fixed factor, such as 3, is also logarithmic:

```java
for (int i = 1; i < n; i = i * 3) {
    System.out.println(i);
}
```

This is O(log n). The logarithm's base does not change the Big O class.

### 4.5 Combining Nested Loop Complexities

| Outer loop | Inner loop | Combined complexity |
|---|---|---|
| O(n) | O(n) | O(n²) |
| O(log n) | O(n) | O(n log n) |
| O(n) | O(1) | O(n) |
| O(log n) | O(log n) | O((log n)²) |

Example:

```java
for (int i = 1; i < n; i = i * 2) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + " " + j);
    }
}
```

The outer loop runs O(log n) times and the inner loop runs O(n) times per outer iteration. Total complexity: **O(n log n)**.

### 4.6 Dominant Terms

The dominant term grows fastest as `n` becomes large.

Example: `T(n) = 3n² + 5n + 10`

- `3n²` is quadratic.
- `5n` is linear.
- `10` is constant.

The quadratic term dominates, so the complexity is **O(n²)**.

For `T(n) = 7n³ + 4n² + 10n + 50`, the dominant term is `n³`, so the complexity is **O(n³)**.

### 4.7 Dropping Constants and Non-Dominant Terms

For Big O analysis:
- Ignore constant coefficients, such as 5 in `5n`.
- Ignore lower-order terms when a higher-order term is present.
- Keep the fastest-growing term.

| Expression | Simplified Big O |
|---|---|
| `5n + 20` | O(n) |
| `8n² + 3n + 15` | O(n²) |
| `100n² + 500n + 1000` | O(n²) |
| `6n³ + 20n² + 100n + 500` | O(n³) |
| `n + n²` | O(n²) |
| `n + n log n` | O(n log n) |

### 4.8 Reliable Analysis Workflow

1. Identify the input size, usually `n`.
2. Identify each loop's starting value, condition, and update.
3. Work out how many times each loop executes.
4. For sequential sections, add the costs.
5. For nested loops, count the combined iterations.
6. Include fixed statements as O(1).
7. Drop constants and non-dominant terms.
8. State the final Big O complexity and explain why.

## 5. Real-Time Examples

- **O(1):** Reading one known array element, such as `arr[0]`.
- **O(n):** Printing every item in a list once.
- **O(n²):** Comparing every item with every other item using two full nested loops.
- **O(log n):** Repeatedly halving a search range.
- **O(n log n):** Performing logarithmically many passes, with each pass processing all `n` items.

These are illustrative examples. Actual complexity depends on the code and data structure operations used.

## 6. Visual Diagrams

**Sequential loops**

```text
Start
  |
  v
First loop: n executions
  |
  v
Second loop: n executions
  |
  v
End

Total: n + n = 2n -> O(n)
```

**Nested loops**

```text
Outer loop: n times
  |
  +-- Inner loop: n times
  +-- Inner loop: n times
  +-- ...
  +-- Inner loop: n times

Total: n * n = n² -> O(n²)
```

**Doubling loop**

```text
1 -> 2 -> 4 -> 8 -> 16 -> 32 -> ...
     multiply by 2 each iteration

Number of iterations grows as log n.
```

**Growth-rate intuition**

```text
O(1)       stays constant
O(log n)   grows slowly
O(n)       grows proportionally to n
O(n log n) grows slightly faster than linear
O(n²)      grows quadratically
O(n³)      grows cubically
```

## 7. Java Implementation

### Example A: Two sequential loops

```java
public class SequentialLoopsExample {

    public static void sequentialLoops(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }

        for (int j = 1; j <= n * n; j++) {
            System.out.println(j);
        }
    }

    public static void main(String[] args) {
        sequentialLoops(3);
    }
}
```

### Example B: Nested loops

```java
public class NestedLoopsExample {

    public static void printPairs(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println(i + " " + j);
            }
        }
    }

    public static void main(String[] args) {
        printPairs(3);
    }
}
```

### Example C: Doubling loop

```java
public class DoublingLoopExample {

    public static void printPowersOfTwo(int n) {
        for (int i = 1; i < n; i *= 2) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        printPowersOfTwo(32);
    }
}
```

## 8. Code Explanation

For Example A:
- The first loop starts at 1 and increments by 1 until it reaches `n`. It runs `n` times.
- The second loop starts at 1 and increments by 1 until it reaches `n * n`. It runs `n²` times.
- The loops are separate, so their costs are added.
- The total is `n + n²`.
- The `n²` term dominates, so the overall time complexity is **O(n²)**.

## 9. Dry Run

Run `sequentialLoops(3)`.

**First loop:**

| Iteration | `i` | Printed |
|---:|---:|---:|
| 1 | 1 | 1 |
| 2 | 2 | 2 |
| 3 | 3 | 3 |

First loop executes 3 times.

**Second loop:**

| Iteration | `j` | Printed |
|---:|---:|---:|
| 1 | 1 | 1 |
| 2 | 2 | 2 |
| 3 | 3 | 3 |
| 4 | 4 | 4 |
| 5 | 5 | 5 |
| 6 | 6 | 6 |
| 7 | 7 | 7 |
| 8 | 8 | 8 |
| 9 | 9 | 9 |

Second loop executes 9 times.

Total: `3 + 9 = 12` loop-body executions. For general `n`, the total is `n + n²`, so the complexity is **O(n²)**.

## 10. Time and Space Complexity

| Pattern | Time complexity |
|---|---|
| Fixed number of statements | O(1) |
| One loop running `n` times | O(n) |
| Two sequential loops of `n` iterations each | O(n) |
| Two full nested loops of `n` iterations each | O(n²) |
| Three full nested loops of `n` iterations each | O(n³) |
| Inner loop with fixed limit inside an `n` loop | O(n) |
| Loop that repeatedly halves or doubles a variable | O(log n) |
| `n` loop containing a logarithmic loop | O(n log n) |
| Two nested logarithmic loops | O((log n)²) |
| Triangular nested loop (`j < i`) | O(n²) |

For the sequential-loops coding challenge:
- **Time complexity:** O(n²).
- **Auxiliary space complexity:** O(1), because the method uses a fixed number of local variables and does not allocate additional collections.

## 11. Common Mistakes

1. Assuming every nested loop is O(n²). Check the inner loop's bound.
2. Multiplying sequential loops. Sequential loops are added, not multiplied.
3. Adding nested-loop costs without counting how often inner work executes.
4. Missing logarithmic updates such as `i *= 2` or `i /= 2`.
5. Keeping constants in Big O. `5n` simplifies to O(n).
6. Keeping non-dominant terms. `n² + n` simplifies to O(n²).
7. Assuming a variable inner bound is always O(n²) without analysis. Derive the sum.
8. Confusing `n²` with `2n`.
9. Ignoring array bounds. An access such as `arr[j]` must stay within valid indices.

## 12. Edge Cases

- If `n` is 0 or 1, a loop may execute zero or one time, but Big O describes growth as input size increases.
- A fixed inner-loop bound remains constant even when the outer loop grows.
- If the inner loop uses `j < i`, the first outer iteration performs zero inner iterations.
- A doubling loop's exact iteration count depends on its starting value and stopping condition, but its asymptotic complexity is logarithmic.
- Integer overflow can occur in Java expressions such as `n * n` for very large `n`. The theoretical analysis assumes the mathematical input-size model.
- Ensure a loop update moves the variable toward termination. A faulty update may cause an infinite loop.

## 13. Problem-Solving Patterns

| Code pattern | Likely complexity |
|---|---|
| `i++` with `i < n` | O(n) |
| `i += 2` with `i < n` | O(n) |
| `i *= 2` with `i < n` | O(log n) |
| `i /= 2` while `i > 1` | O(log n) |
| Full `n` loop inside full `n` loop | O(n²) |
| Fixed-count inner loop inside `n` loop | O(n) |
| `j < i` inside `i < n` | O(n²) |
| `n` loop containing a doubling loop | O(n log n) |

Remember:
- **Sequential:** add.
- **Nested:** count combined iterations.
- **Fixed bound:** treat as a constant.
- **Dominant term:** keep the fastest-growing term.

## 14. Practice Problems from the Session

The 15 Java-method analysis questions practised in this session:

| No. | Code pattern | Correct complexity |
|---:|---|---|
| 1 | One loop from 0 to `n - 1` | O(n) |
| 2 | Two full nested `n` loops | O(n²) |
| 3 | Two sequential `n` loops | O(n) |
| 4 | `n` loop with fixed inner limit 10 | O(n) |
| 5 | One loop that doubles its counter | O(log n) |
| 6 | Nested loop with inner bound `j < i` | O(n²) |
| 7 | Doubling outer loop and full `n` inner loop | O(n log n) |
| 8 | Full `n` outer loop and doubling inner loop | O(n log n) |
| 9 | Sequential O(n) and O(log n) loops | O(n) |
| 10 | Three full nested `n` loops | O(n³) |
| 11 | Two nested doubling loops | O((log n)²) |
| 12 | Sequential O(n) and O(n²) loops | O(n²) |
| 13 | Outer loop with one statement and a full `n` inner loop | O(n²) |
| 14 | Sequential O(n) loop and O(n log n) nested section | O(n log n) |
| 15 | Sequential O(n log n) nested section and O(n²) loop | O(n²) |

**Coding challenge:** Implement two sequential loops: the first prints 1 through `n`, and the second prints 1 through `n²`. The learner completed this challenge successfully.

## 15. Interview Questions and Answers

### Q1. What is the time complexity of two sequential loops, each running `n` times?

**Answer:** O(n). Their costs are added: `n + n = 2n`. Drop the constant factor.

### Q2. What is the time complexity of two nested loops, each running `n` times?

**Answer:** O(n²). The inner loop runs `n` times for each of the `n` outer iterations.

### Q3. Does every nested loop have O(n²) complexity?

**Answer:** No. The bounds matter. An `n` loop with an inner loop that always runs 5 times has O(5n), which simplifies to O(n).

### Q4. What is the complexity of a loop that doubles its counter each iteration?

**Answer:** O(log n), when the loop progresses toward a bound proportional to `n`. The counter grows by a constant factor.

### Q5. What is the complexity of a loop that halves its counter each iteration?

**Answer:** O(log n), when it starts proportional to `n` and stops at a constant threshold. Each iteration reduces the remaining value by a constant factor.

### Q6. What is the complexity of `3n² + 5n + 10`?

**Answer:** O(n²). The quadratic term grows faster than the linear and constant terms.

### Q7. Why are constants dropped in Big O notation?

**Answer:** Big O describes the growth rate as input size increases. Constant multipliers do not change the asymptotic growth class.

### Q8. What is the complexity of `n + n log n`?

**Answer:** O(n log n). `n log n` grows faster than `n`, so it is the dominant term.

### Q9. What is the complexity of a loop inside another loop where the inner loop runs from 0 to `i - 1`?

**Answer:** O(n²). The total is `0 + 1 + ... + (n - 1) = n(n - 1)/2`, which is quadratic.

### Q10. What is the difference between sequential and nested loops?

**Answer:** Sequential loops run one after another, so add their costs. Nested loops run inside one another, so calculate the total inner executions across outer iterations.

## 16. Revision Summary

- Fixed number of operations: O(1).
- One full loop over `n`: O(n).
- Sequential sections: add their costs.
- Nested loops: count the combined iterations.
- Fixed inner-loop bound: constant factor.
- Doubling and halving loops: O(log n).
- `n` loop with a logarithmic loop inside: O(n log n).
- Triangular nested loop: O(n²).
- Drop constant coefficients.
- Drop non-dominant terms.
- Keep the fastest-growing term.

**Key rule:** Sequential loops → Add. Nested loops → Analyze their combined iterations. Then simplify by keeping the dominant term.

## 17. Self-Assessment

- [x] I can recognize O(1), O(n), and O(n²) loop patterns.
- [x] I can analyze sequential loops.
- [x] I can analyze nested loops.
- [x] I understand why a fixed inner loop does not add another factor of `n`.
- [x] I can recognize halving and doubling loops.
- [x] I can identify dominant terms.
- [x] I can drop constants and non-dominant terms.
- [x] I completed 15 Java-method analysis questions.
- [x] I implemented the sequential-loops coding challenge.
- [x] I explained why the coding challenge has O(n²) time complexity.

**Session result:** DSA 4 was explicitly marked completed by the learner.

## 18. Further Learning

- Review the loop patterns by writing small Java methods and predicting complexity before running them.
- Practise explaining why sequential loops are added and nested loops require combined iteration counts.
- Revisit incorrect practice questions and derive answers from loop bounds.
- Continue to the next session in the approved DSA timetable only after this session is complete.

**Next timetable session:** DSA 5 – Recurrence Relations and Recursion-Tree Analysis. Follow the timetable in order.
