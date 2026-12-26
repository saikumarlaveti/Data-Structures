# DSA 2 – Time Complexity: Big O, Omega and Theta

**Level:** Beginner | **Recommended duration:** 90 minutes | **Status:** Completed

## 1. Topic Overview

Time complexity describes how an algorithm's number of operations grows as input size `n` increases. It is not an exact measurement of seconds. It helps compare how algorithms scale.

The three main asymptotic notations are:
- **Big O — O:** asymptotic upper bound.
- **Big Omega — Ω:** asymptotic lower bound.
- **Big Theta — Θ:** asymptotically tight bound.

## 2. Learning Objectives

By the end of this session, you should be able to:
1. Explain time complexity and input size `n`.
2. Distinguish O, Ω and Θ.
3. Distinguish asymptotic bounds from best-, average- and worst-case analysis.
4. Recognize constant, logarithmic, linear, quadratic, cubic, exponential and factorial growth.
5. Analyze simple Java loops, nested loops and sequential code sections.
6. Identify dominant terms in simple operation-count expressions.
7. Explain linear search's best, average and worst cases.
8. Distinguish the number of permutations from the work to write all permutations.

## 3. Prerequisites

- Java variables, arithmetic and `for` loops.
- Nested loops.
- Arrays and array indexing.
- Basic method reading.

## 4. Detailed Explanation

### 4.1 Input size and operation growth

Consider:

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}
```

If `n` is 5, the loop runs 5 times; if `n` is 100, it runs 100 times. Its operation count grows in proportion to `n`, so its tight complexity is Θ(n).

### 4.2 Big O — upper bound

Big O describes an asymptotic upper bound on growth. It is commonly used to report worst-case complexity, but **Big O does not inherently mean worst case**.

For the loop above, O(n) is a valid upper bound. Since the loop always performs work proportional to `n`, Θ(n) is a tighter description.

### 4.3 Big Omega — lower bound

Big Omega describes an asymptotic lower bound. For the exact `n`-iteration loop, Ω(n) is a valid lower bound.

### 4.4 Big Theta — tight bound

Big Theta describes a tight asymptotic bound. A function is Θ(g(n)) when it is both O(g(n)) and Ω(g(n)).

For an exact `n`-iteration loop, the complexity is Θ(n), and it is also O(n) and Ω(n).

### 4.5 Compare the notations

| Notation | Meaning |
|---|---|
| O(g(n)) | Upper bound |
| Ω(g(n)) | Lower bound |
| Θ(g(n)) | Tight bound (both upper and lower) |

Do not confuse these notations with best, average and worst cases. The notations describe bounds; best, average and worst describe behaviour over different inputs.

### 4.6 Best, average and worst case: linear search

```java
public static int linearSearch(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) {
            return i;
        }
    }
    return -1;
}
```

- **Best case:** target is at the first position; one comparison; Θ(1).
- **Worst case:** target is last or absent; up to `n` comparisons; Θ(n).
- **Average successful search:** if each position is equally likely, average comparisons are `(1 + 2 + ... + n) / n = (n + 1) / 2`, which is Θ(n).

| Case | Comparisons | Complexity |
|---|---:|---|
| Best | 1 | Θ(1) |
| Average successful search, uniform position | (n + 1) / 2 | Θ(n) |
| Worst | n | Θ(n) |

The average-case result depends on the input-distribution assumption.

### 4.7 Common growth rates

**Constant — O(1):** a fixed amount of work, such as reading `arr[2]`.

**Logarithmic — O(log n):** the remaining work is repeatedly divided by a constant factor. Binary search on sorted data is a common example.

**Linear — O(n):** one pass through `n` items.

**Quadratic — O(n²):** two independent loops each run `n` times.

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + j);
    }
}
```

There are `n × n` iterations.

**Cubic — O(n³):** three independent loops each run `n` times; total `n × n × n`.

**Exponential — O(2ⁿ):** can arise when an algorithm explores two recursive branches at each level. Naive recursive Fibonacci has O(2ⁿ) as a common upper bound; its tighter standard asymptotic growth is Θ(φⁿ), where φ is the golden ratio.

**Factorial — O(n!):** the number of permutations of `n` distinct elements is `n!`.

For four distinct elements, `4! = 4 × 3 × 2 × 1 = 24`.

Important distinction:
- Number of permutations: `n!`.
- Writing all `n` elements in each permutation: Θ(n × n!)` output work.

### 4.8 Growth-rate order

For sufficiently large `n`:

\[
O(1) < O(\log n) < O(n) < O(n\log n) < O(n^2) < O(n^3) < O(2^n) < O(n!)
\]

The logarithm base does not affect Big O when the base is a fixed constant greater than 1.

### 4.9 Dominant terms and constants

For large `n`, the fastest-growing term dominates:

\[
3n^2 + 5n + 2 = \Theta(n^2)
\]

\[
7n^3 + 4n^2 + 10n + 50 = \Theta(n^3)
\]

Sequential sections are added:

\[
n + n^2 = \Theta(n^2)
\]

A fixed step such as `i += 5` still gives Θ(n), because constant factors are ignored in asymptotic growth.

## 5. Real-Time and Programming Examples

| Complexity | Example |
|---|---|
| O(1) | Access one array index |
| O(log n) | Binary search in sorted data |
| O(n) | Visit every item in a list |
| O(n²) | Compare pairs using two full nested loops |
| O(n³) | Three independent full nested loops |
| O(2ⁿ) | Explore two recursive choices per level |
| O(n!) | Enumerate every permutation |

These are representative patterns; always inspect the actual algorithm.

## 6. Visual Diagrams

### Asymptotic bounds

```text
             Growth
               ^
 Upper bound   |      O(g(n))
               |     /
 Actual growth |    /  Θ(g(n))
               |   /
 Lower bound   |  /   Ω(g(n))
               +-----------------> n
```

- O is an upper bound.
- Ω is a lower bound.
- Θ is a matching upper and lower bound.

### Nested loops

```text
Outer loop: n iterations
    Inner loop: n iterations
        Perform one operation

Total = n × n = n²
```

### Linear search

```text
[10] [20] [30] [40] [50]
 ^
 Best case: target found at first position.

Worst case: inspect all n elements.
```

## 7. Java Implementations

### O(1)

```java
int[] numbers = {10, 20, 30, 40, 50};
System.out.println(numbers[2]);
```

### O(n)

```java
for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}
```

### O(n²)

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + j);
    }
}
```

### O(log n): halving

```java
for (int i = n; i > 1; i /= 2) {
    System.out.println(i);
}
```

### O(log n): doubling

```java
for (int i = 1; i < n; i *= 2) {
    System.out.println(i);
}
```

Assume positive `n` and no integer-overflow issue before termination.

## 8. Code Explanation: 10 Snippets

### Snippet 1 — Single loop

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}
```

Runs `n` times: Θ(n).

### Snippet 2 — Two sequential loops

```java
for (int i = 0; i < n; i++) System.out.println(i);
for (int j = 0; j < n; j++) System.out.println(j);
```

Total `n + n = 2n`: Θ(n).

### Snippet 3 — Two nested loops

```java
for (int i = 0; i < n; i++)
    for (int j = 0; j < n; j++)
        System.out.println(i + j);
```

Total `n × n`: Θ(n²).

### Snippet 4 — Linear loop followed by nested loops

```java
for (int i = 0; i < n; i++) System.out.println(i);

for (int j = 0; j < n; j++)
    for (int k = 0; k < n; k++)
        System.out.println(j + k);
```

Total `n + n²`: Θ(n²).

### Snippet 5 — Halving

```java
for (int i = n; i > 1; i /= 2) System.out.println(i);
```

The value halves each time: Θ(log n).

### Snippet 6 — Doubling

```java
for (int i = 1; i < n; i *= 2) System.out.println(i);
```

The value doubles each time: Θ(log n).

### Snippet 7 — Three sequential loops

```java
for (int i = 0; i < n; i++) System.out.println(i);
for (int j = 0; j < n; j++) System.out.println(j);
for (int k = 0; k < n; k++) System.out.println(k);
```

Total `3n`: Θ(n).

### Snippet 8 — Three nested loops

```java
for (int i = 0; i < n; i++)
    for (int j = 0; j < n; j++)
        for (int k = 0; k < n; k++)
            System.out.println(i + j + k);
```

Total `n³`: Θ(n³).

### Snippet 9 — Linear outer loop and logarithmic inner loop

```java
for (int i = 0; i < n; i++) {
    for (int j = 1; j < n; j *= 2) {
        System.out.println(i + j);
    }
}
```

Outer Θ(n), inner Θ(log n): Θ(n log n).

### Snippet 10 — Two nested halving loops

```java
for (int i = n; i > 1; i /= 2) {
    for (int j = n; j > 1; j /= 2) {
        System.out.println(i + j);
    }
}
```

Outer Θ(log n), inner Θ(log n) each time: Θ((log n)²).

### Additional sequential example

```java
for (int i = 1; i < n; i *= 2) System.out.println(i);

for (int j = 0; j < n * n; j++) System.out.println(j);
```

Total `log n + n²`: Θ(n²).

## 9. Dry Runs

### A. Linear loop

```java
for (int i = 0; i < 4; i++) {
    System.out.println(i);
}
```

| Iteration | i | Output |
|---:|---:|---:|
| 1 | 0 | 0 |
| 2 | 1 | 1 |
| 3 | 2 | 2 |
| 4 | 3 | 3 |

Four iterations for `n = 4`; in general Θ(n).

### B. Doubling loop

```java
for (int i = 1; i < 16; i *= 2) {
    System.out.println(i);
}
```

| Iteration | i |
|---:|---:|
| 1 | 1 |
| 2 | 2 |
| 3 | 4 |
| 4 | 8 |

The next value is 16 and the condition fails. The number of iterations grows logarithmically: Θ(log n).

### C. Nested loops

```java
for (int i = 0; i < 2; i++) {
    for (int j = 0; j < 3; j++) {
        System.out.println(i + ", " + j);
    }
}
```

| Outer i | Inner j values | Operations |
|---:|---|---:|
| 0 | 0, 1, 2 | 3 |
| 1 | 0, 1, 2 | 3 |

Total = `2 × 3 = 6`. When both bounds are `n`, the pattern is Θ(n²).

## 10. Time and Space Complexity

This session focuses on time complexity. Space complexity and auxiliary space are the next session's topics.

| Pattern | Time complexity |
|---|---|
| Fixed amount of work | Θ(1) |
| One full loop | Θ(n) |
| Two independent full nested loops | Θ(n²) |
| Three independent full nested loops | Θ(n³) |
| Repeated halving or doubling | Θ(log n) |
| n iterations with a logarithmic inner loop | Θ(n log n) |
| Two nested logarithmic loops | Θ((log n)²) |
| Naive recursive Fibonacci | O(2ⁿ) common upper bound; tighter Θ(φⁿ) |
| Write all n elements of all permutations | Θ(n × n!) |

## 11. Common Mistakes

1. **“Big O always means worst case.”** Big O is an upper bound; it is often used to report worst-case complexity but is not synonymous with it.
2. **“Omega is an upper bound.”** Omega is a lower bound.
3. **“Theta means average case.”** Theta means a tight bound.
4. **“A step of 5 gives O(n/5) as a separate class.”** It is Θ(n); constants do not change the growth class.
5. **“Every nested loop is n².”** Inspect each loop's actual iteration count.
6. **“Sequential loops are multiplied.”** Sequential sections are added, then the dominant term is kept.
7. **“Average linear-search comparisons are exactly n/2.”** Under a uniform successful-target assumption, the exact average is (n + 1) / 2, and the complexity is Θ(n).
8. **“The number of permutations equals the cost of writing all permutations.”** There are n! permutations; writing n elements per permutation costs Θ(n × n!).
9. **“2ⁿ grows faster than n!.”** Factorial growth eventually exceeds 2ⁿ.
10. **“Big O gives runtime in seconds.”** It describes asymptotic growth, not exact wall-clock time.

## 12. Edge Cases

When analyzing code, check:
- What happens for `n = 0` or `n = 1`?
- Can a loop execute zero times?
- Does a doubling loop risk integer overflow before it terminates?
- Is the search target guaranteed to be present?
- What input distribution is assumed for average-case analysis?
- Does the inner loop depend on the outer loop variable?
- Does the algorithm write or copy the complete output?

Asymptotic analysis describes growth for sufficiently large inputs; small-input behaviour does not normally change the growth class.

## 13. Problem-Solving Patterns

Use this process:
1. Identify the input size `n`.
2. Identify the operation being repeated.
3. Count each loop's iterations.
4. Add operation counts for sequential sections.
5. Analyze the inner loop for every outer iteration in nested loops.
6. Recognize repeated halving or doubling as logarithmic.
7. Keep the dominant term.
8. State O, Ω or Θ appropriately.
9. If asked for best, average or worst case, analyze that case explicitly.
10. State assumptions, such as a uniform target position for average linear search.

## 14. Practice Problems from the Timetable

### Part A — Analyze 10 snippets

Find the tight time complexity of each.

**1.**
```java
for (int i = 0; i < n; i++) System.out.println(i);
```

**2.**
```java
for (int i = 0; i < n; i++) System.out.println(i);
for (int j = 0; j < n; j++) System.out.println(j);
```

**3.**
```java
for (int i = 0; i < n; i++)
    for (int j = 0; j < n; j++)
        System.out.println(i + j);
```

**4.**
```java
for (int i = 0; i < n; i++) System.out.println(i);
for (int j = 0; j < n; j++)
    for (int k = 0; k < n; k++)
        System.out.println(j + k);
```

**5.**
```java
for (int i = n; i > 1; i /= 2) System.out.println(i);
```

**6.**
```java
for (int i = 1; i < n; i *= 2) System.out.println(i);
```

**7.**
```java
for (int i = 0; i < n; i++) System.out.println(i);
for (int j = 0; j < n; j++) System.out.println(j);
for (int k = 0; k < n; k++) System.out.println(k);
```

**8.**
```java
for (int i = 0; i < n; i++)
    for (int j = 0; j < n; j++)
        for (int k = 0; k < n; k++)
            System.out.println(i + j + k);
```

**9.**
```java
for (int i = 0; i < n; i++)
    for (int j = 1; j < n; j *= 2)
        System.out.println(i + j);
```

**10.**
```java
for (int i = n; i > 1; i /= 2)
    for (int j = n; j > 1; j /= 2)
        System.out.println(i + j);
```

### Part B — Five easy exercises

1. A loop executes exactly `n` times. Give its tight complexity.
2. Two sequential loops each execute `n` times. Give the total tight complexity.
3. A loop starts at 1 and doubles its counter until it reaches `n`. Give its tight complexity.
4. An outer loop executes `n` times; its inner loop doubles a counter until it reaches `n`. Give the total tight complexity.
5. Three nested loops each execute `n` times. Give the total tight complexity.

### Part C — Concept checks

1. Why does Big O not automatically mean worst case?
2. Explain the difference between Ω(n) and Θ(n).
3. Under a uniform successful-search assumption, what is the average number of linear-search comparisons?
4. Why is `n + n²` in Θ(n²)?
5. Explain the difference between n! permutations and Θ(n × n!) output work.

## 15. Interview Questions and Answers

**Q1. What is time complexity?**  
It describes how an algorithm's operation count grows as input size increases; it is not an exact time in seconds.

**Q2. What is Big O?**  
An asymptotic upper bound. It is often used for worst-case analysis but does not inherently mean worst case.

**Q3. What is Big Omega?**  
An asymptotic lower bound.

**Q4. What is Big Theta?**  
A tight asymptotic bound: both an upper and lower bound.

**Q5. What are best, average and worst cases?**  
They describe behaviour for the most favourable input, expected behaviour under an input-distribution assumption, and least favourable input.

**Q6. What is array index access complexity?**  
O(1), assuming ordinary array indexing.

**Q7. What is binary search complexity?**  
O(log n) on sorted data, because it halves the remaining search range each iteration.

**Q8. What is the complexity of one full loop?**  
Θ(n), if it performs a constant amount of work for each of n iterations.

**Q9. What is the complexity of two independent nested full loops?**  
Θ(n²), because there are n × n iterations.

**Q10. What is the complexity of three independent nested full loops?**  
Θ(n³), because there are n × n × n iterations.

**Q11. What is the complexity of repeated halving?**  
Θ(log n), when starting proportional to n and halving to a constant threshold.

**Q12. What is the complexity of repeated doubling?**  
Θ(log n), when starting from a positive constant and doubling until reaching n.

**Q13. What is average successful linear-search complexity?**  
Θ(n), assuming each target position is equally likely. The exact average comparisons are (n + 1) / 2.

**Q14. Why do we drop constants?**  
A fixed multiplicative constant does not change asymptotic growth.

**Q15. Which grows faster, 2ⁿ or n!?**  
n! eventually grows faster than 2ⁿ.

**Q16. What is the output cost of writing every permutation of n elements?**  
Θ(n × n!): there are n! permutations and n elements to write in each.

## 16. Revision Summary

- Time complexity describes operation-count growth with input size.
- O = upper bound; Ω = lower bound; Θ = tight bound.
- Best, average and worst cases are distinct from asymptotic notation.
- Linear search: best Θ(1), average Θ(n) under the uniform successful-target assumption, worst Θ(n).
- One full loop: Θ(n).
- Two independent full nested loops: Θ(n²).
- Three independent full nested loops: Θ(n³).
- Repeated halving/doubling: Θ(log n).
- Sequential sections are added; keep the dominant term.
- Number of permutations = n!; writing each full permutation costs Θ(n × n!).
- Factorial growth eventually exceeds 2ⁿ.

\[
O(1) < O(\log n) < O(n) < O(n\log n) < O(n^2) < O(n^3) < O(2^n) < O(n!)
\]

## 17. Self-Assessment

Mark each item when you can do it without looking at the notes.

- [ ] Explain time complexity in my own words.
- [ ] Distinguish O, Ω and Θ.
- [ ] Explain why Big O does not automatically mean worst case.
- [ ] Explain best, average and worst cases.
- [ ] Analyze linear search in all three cases.
- [ ] Recognize O(1), O(log n), O(n), O(n²), O(n³), O(2ⁿ) and O(n!).
- [ ] Analyze single loops and sequential loops.
- [ ] Analyze nested loops.
- [ ] Recognize halving and doubling loops.
- [ ] Identify the dominant term.
- [ ] Explain the cost of generating and writing permutations.

**Completion note:** DSA 2 was explicitly confirmed as completed after targeted revision and a final checkpoint.

## 18. Further Learning

Practise analyzing Java methods and explaining your reasoning aloud. Before DSA 3, notice what an algorithm stores while it runs: input data, local variables, additional arrays and recursive calls.

**Next timetable session:** DSA 3 — Space Complexity and Auxiliary Space.
