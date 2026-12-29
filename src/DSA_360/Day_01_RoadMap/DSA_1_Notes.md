# DSA 1 – DSA Roadmap, Problem-Solving Workflow and Java Setup

**Session:** DSA 1  
**Difficulty:** Beginner  
**Estimated time:** 60 minutes  
**Status:** Completed by learner  
**Primary language:** Java  
**Practice project:** Java-DSA-Practice

---

## 1. Topic Overview

Data Structures and Algorithms (DSA) is the foundation of problem-solving in programming.

- **Data structures** organize and store data so that it can be accessed and modified effectively.
- **Algorithms** are clear, finite, step-by-step procedures for solving problems.

For example, if an application stores employee records, the data structure determines how those records are organized. The search algorithm determines how the application finds a particular employee.

DSA matters because it helps developers:

- choose suitable ways to organize data;
- solve problems correctly and efficiently;
- reason about execution time and memory usage;
- handle larger inputs;
- explain technical decisions in interviews.

This session establishes a repeatable workflow for approaching DSA problems and a Java environment for practising them.

## 2. Learning Objectives

After this session, you should be able to:

1. Explain the difference between data structures and algorithms.
2. Identify the main categories of data structures and algorithms.
3. Read input constraints and understand why they matter.
4. Describe a problem-solving workflow from understanding to testing.
5. Develop a straightforward brute-force solution before optimizing.
6. Explain why an algorithm is correct using initialization, maintenance and termination.
7. Set up a Java DSA practice project and reusable solution structure.
8. Read integer and array input using `Scanner`.
9. Recognize when `BufferedReader` may be useful.
10. Test normal and edge-case inputs.
11. Recognize possible integer overflow and select an appropriate numeric type.
12. Analyse the time and auxiliary space complexity of simple array traversals.

## 3. Prerequisites

The session assumes basic familiarity with:

- Java classes and the `main` method;
- primitive variables such as `int` and `long`;
- arrays and array indexing;
- `for` loops and enhanced `for` loops;
- `if` statements;
- methods, parameters and return values;
- importing Java classes.

If any of these are unfamiliar, revise them before attempting more advanced DSA problems.

## 4. Detailed Explanation

### 4.1 Data Structures and Algorithms

A data structure is a way to arrange data. An algorithm is a method for processing that data.

Examples of data structures:

**Linear data structures**
- Arrays
- Strings
- Linked lists
- Stacks
- Queues

**Non-linear data structures**
- Trees
- Graphs
- Heaps
- Tries

Examples of algorithmic topics:
- Searching and sorting
- Recursion
- Two pointers
- Prefix sums
- Sliding windows
- Greedy algorithms
- Backtracking
- Dynamic programming

These categories are a preview of later sessions in the timetable.

### 4.2 Problem-solving workflow

Use the following workflow for each coding problem:

1. **Understand the problem.** Identify what is given, what must be returned or printed, and any special conditions.
2. **Read the constraints.** Find the input limits, value ranges and any guarantees such as sorted input.
3. **Work through examples.** Trace small inputs manually and include a boundary case.
4. **Develop a brute-force approach.** Start with a straightforward solution that is easy to reason about.
5. **Check correctness.** Explain why the approach produces the required result for every valid input.
6. **Look for improvements.** Identify repeated work or a better-fitting data structure or algorithm.
7. **Analyse complexity.** Estimate time and auxiliary space.
8. **Implement in Java.** Keep input/output separate from the core solution where practical.
9. **Test.** Check normal, boundary and unusual inputs.
10. **Review.** Make sure the implementation matches the reasoning and constraints.

Do not optimize before understanding the problem. A simple correct baseline is useful for comparing a more sophisticated approach.

### 4.3 Input constraints

Constraints describe the valid input range. For example:

```text
1 <= n <= 100000
-100000 <= arr[i] <= 100000
```

This means:
- the array has at least one element;
- the array can contain up to 100,000 elements;
- each element is between -100,000 and 100,000 inclusive.

Constraints influence algorithm and data-type choices.

For an input size `n = 100000`, rough operation-growth comparisons are:

| Complexity | Approximate growth |
|---|---:|
| O(1) | 1 |
| O(log n) | about 17 |
| O(n) | 100,000 |
| O(n log n) | about 1.66 million |
| O(n²) | 10 billion |

These are illustrative counts, not guaranteed execution times. Actual performance depends on implementation, hardware and operation costs.

A single O(n) traversal is usually a reasonable starting point for 100,000 elements. An O(n²) approach may be too slow, depending on the problem and time limit.

### 4.4 Brute force

Brute force is a direct approach that checks candidates or possibilities systematically.

For example, linear search checks array elements from left to right until it finds the target or reaches the end.

```java
public static int linearSearch(int[] numbers, int target) {
    for (int i = 0; i < numbers.length; i++) {
        if (numbers[i] == target) {
            return i;
        }
    }
    return -1;
}
```

- Best case: O(1), if the first element matches.
- Worst case: O(n), if the target is last or absent.
- Auxiliary space: O(1).

Brute force is useful when:
- input sizes are small;
- a simple baseline is needed;
- the straightforward approach is already fast enough;
- correctness needs to be established before optimization.

### 4.5 Optimization

Optimization improves a solution's resource usage while preserving correctness.

Common goals:
- reduce time complexity;
- reduce auxiliary space;
- avoid repeated calculations;
- choose a data structure that supports the required operations efficiently.

Example: searching a sorted array.

Linear search is O(n). Binary search is O(log n), because each comparison eliminates approximately half of the remaining search range.

Binary search requires sorted data. It cannot be applied directly to an arbitrary unsorted array.

A safe binary-search midpoint expression is:

```java
int mid = left + (right - left) / 2;
```

### 4.6 Proving correctness

A program that compiles and runs is not necessarily correct. Correctness means the algorithm returns the required result for every valid input.

For a loop, a useful reasoning technique is a **loop invariant**: a statement that remains true at the start of each iteration.

For finding the maximum element:
- **Initialization:** `max` starts as the first array element, so it is the maximum of the elements examined so far.
- **Maintenance:** Each new element is compared with `max`. If it is larger, `max` is updated. Thus `max` remains the largest among all elements examined so far.
- **Termination:** The loop ends after every element has been examined. Therefore `max` is the maximum of the complete array.

This is a correctness argument, not just an example trace.

### 4.7 Java practice project setup

A suggested Maven project structure:

```text
Java-DSA-Practice/
├── pom.xml
└── src/
    └── main/
        └── java/
            └── com/
                └── dsa/
                    ├── fundamentals/
                    ├── arrays/
                    ├── strings/
                    ├── hashing/
                    ├── twopointers/
                    └── prefixsum/
```

For this session, create a Java class inside `fundamentals`. Add packages as the roadmap reaches those topics.

The project can use Java 21, as selected in the lesson setup.

### 4.8 Reusable solution structure

A useful structure separates input/output from the algorithm:

```java
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read input.
        // Call the solution method.
        // Print the result.

        scanner.close();
    }

    public static int solve(int[] numbers) {
        // Algorithm goes here.
        return 0;
    }
}
```

Benefits:
- the algorithm can be tested independently;
- input/output code does not obscure the logic;
- methods can be reused;
- code is easier to review.

Choose the return type based on the problem's possible answer range. For a sum that may exceed `int`, use `long`.

### 4.9 Reading input with Scanner

Import:

```java
import java.util.Scanner;
```

Common methods:

| Method | Reads |
|---|---|
| `nextInt()` | An integer |
| `nextLong()` | A long integer |
| `nextDouble()` | A decimal number |
| `next()` | One token/word |
| `nextLine()` | The remaining/current line |
| `nextBoolean()` | A boolean token |

Read an array:

```java
Scanner scanner = new Scanner(System.in);

int n = scanner.nextInt();
int[] numbers = new int[n];

for (int i = 0; i < n; i++) {
    numbers[i] = scanner.nextInt();
}

scanner.close();
```

If `nextInt()` is followed by `nextLine()`, the line separator can remain after the integer token. Consume the rest of that line when you intend to read the next full line:

```java
int age = scanner.nextInt();
scanner.nextLine();
String name = scanner.nextLine();
```

### 4.10 Reading input with BufferedReader

`BufferedReader` reads text. Convert numeric text explicitly:

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        String name = br.readLine();

        System.out.println(n);
        System.out.println(name);
    }
}
```

Comparison:

| Feature | Scanner | BufferedReader |
|---|---|---|
| Ease of use | Simpler | Requires parsing |
| Integer input | `nextInt()` | `Integer.parseInt(...)` |
| Full-line input | `nextLine()` | `readLine()` |
| Large input | Generally more overhead | Generally lower input-reading overhead |

Start with `Scanner` while learning. Consider `BufferedReader` when input volume or platform constraints make it useful.

### 4.11 Testing habits and edge cases

Testing checks whether actual output matches expected output.

For an array problem, consider:

| Case | Example | Why test it? |
|---|---|---|
| Normal | `{10, 20, 30}` | Basic behaviour |
| Single element | `{7}` | Minimum valid size |
| All negative | `{-10, -5, -20}` | Avoid incorrect zero initialization |
| Duplicates | `{5, 5, 5}` | Repeated values |
| Zero | `{0, 10, 0}` | Zero handling |
| Empty array | `{}` | Invalid or specially handled input |
| Null reference | `null` | Invalid reference handling |
| Large values | `{100000, 200000}` | Numeric range and overflow |

Only test empty or null input as invalid cases if the problem's constraints or method contract allow those inputs. If the problem guarantees `n >= 1`, the submitted solution may rely on that guarantee, but a reusable method can still validate its inputs.

### 4.12 Integer overflow

Java `int` is a 32-bit signed integer:

- Minimum: -2,147,483,648
- Maximum: 2,147,483,647

Java `long` is a 64-bit signed integer:

- Minimum: -9,223,372,036,854,775,808
- Maximum: 9,223,372,036,854,775,807

For the timetable's array-sum constraints:

```text
1 <= n <= 100000
-100000 <= arr[i] <= 100000
```

The largest possible positive sum is:

```text
100000 * 100000 = 10000000000
```

That is greater than the maximum `int`, so the sum should use `long`.

Correct:

```java
long sum = 0;

for (int number : numbers) {
    sum += number;
}
```

Be careful: this can still overflow before assignment:

```java
int a = 2_000_000_000;
int b = 1_000_000_000;
long result = a + b; // Addition is performed as int first.
```

Correct alternatives:

```java
long result = (long) a + b;
```

or declare the operands as `long`:

```java
long a = 2_000_000_000L;
long b = 1_000_000_000L;
long result = a + b;
```

A cast before multiplication is also important:

```java
long product = (long) a * b;
```

### 4.13 Assertions

Assertions can check assumptions during development:

```java
int age = 26;
assert age >= 18 : "Age must be at least 18";
```

Assertions are disabled by default. Enable them with `-ea` in the JVM options.

Do not use assertions as a replacement for validating external input. They are primarily a development and debugging aid.

## 5. Real-Time Examples

1. **Employee search:** Employee records are the data; a search algorithm finds a matching employee.
2. **Contact lookup:** A simple scan is a brute-force baseline. A suitable indexed or hashed structure can improve lookup performance.
3. **Large transaction totals:** A transaction list may contain enough values that an `int` sum overflows; use a type whose range is sufficient.
4. **Online coding assessment:** Constraints help decide whether a nested-loop solution is feasible.
5. **Application input:** Validate assumptions such as array size before accessing `numbers[0]`.

## 6. Visual Diagrams

### 6.1 Problem-solving workflow

```text
Understand the problem
        |
        v
Read constraints
        |
        v
Try examples and edge cases
        |
        v
Build a brute-force solution
        |
        v
Reason about correctness
        |
        v
Optimize if useful
        |
        v
Analyse time and space
        |
        v
Implement in Java
        |
        v
Test and review
```

### 6.2 Linear search

Find target `70`:

```text
Index:   0    1    2    3    4    5    6    7
Array:  10   20   30   40   50   60   70   80
                               Check each element --->
                                      Target found at index 6
```

### 6.3 Binary search

For the sorted array:

```text
[10, 20, 30, 40, 50, 60, 70, 80]
                  ^
                mid = 40

Target 70 > 40, so continue in the right half:

[50, 60, 70, 80]
      ^
    mid = 60

Target 70 > 60, so continue right:

[70, 80]
 ^
mid = 70  -> found
```

### 6.4 Maximum-element traversal

```text
Array: [10, 50, 20, 80, 30]

max = 10
       |
Compare 50 -> max = 50
Compare 20 -> max = 50
Compare 80 -> max = 80
Compare 30 -> max = 80

Answer = 80
```

## 7. Java Implementation

### 7.1 Warm-up 1: Calculate array sum

```java
import java.util.Scanner;

public class ArraySum {

    public static long calculateSum(int[] numbers) {
        long sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        long result = calculateSum(numbers);
        System.out.println("Sum: " + result);

        scanner.close();
    }
}
```

Example input:

```text
5
2 4 6 8 10
```

Output:

```text
Sum: 30
```

### 7.2 Warm-up 2: Find maximum element

```java
import java.util.Scanner;

public class FindMaximum {

    public static int findMaximum(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException(
                    "Array cannot be null or empty"
            );
        }

        int max = arr[0];

        for (int digit : arr) {
            if (digit > max) {
                max = digit;
            }
        }

        return max;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int length = scanner.nextInt();
        int[] arr = new int[length];

        for (int i = 0; i < length; i++) {
            arr[i] = scanner.nextInt();
        }

        int result = findMaximum(arr);
        System.out.println("Maximum element: " + result);

        scanner.close();
    }
}
```

Example input:

```text
5
10 50 20 80 30
```

Output:

```text
Maximum element: 80
```

The method handles a non-empty array. It throws an exception for a null or empty array rather than attempting to access the first element.

## 8. Code Explanation

### 8.1 Array sum

- `int n = scanner.nextInt();` reads the array size.
- `new int[n]` creates an array with `n` positions.
- The indexed `for` loop reads each element into the array.
- `calculateSum(numbers)` calls the separate algorithm method.
- `long sum = 0` uses a wide enough type for the maximum sum under the stated constraints.
- The enhanced `for` loop visits each element once.
- `return sum` sends the calculated result back to the caller.

### 8.2 Find maximum

- The null/empty check prevents invalid access to `arr[0]`.
- `int max = arr[0]` initializes the maximum from actual input data.
- The enhanced `for` loop visits every array element.
- `if (digit > max)` checks whether the current element is larger.
- `max = digit` updates the current maximum when needed.
- `return max` returns the largest value after traversal.

## 9. Dry Run

### 9.1 Array sum

Input:

```text
[2, 4, 6, 8, 10]
```

| Step | Current element | Sum before | Sum after |
|---:|---:|---:|---:|
| Initial | — | — | 0 |
| 1 | 2 | 0 | 2 |
| 2 | 4 | 2 | 6 |
| 3 | 6 | 6 | 12 |
| 4 | 8 | 12 | 20 |
| 5 | 10 | 20 | 30 |

Final sum: `30`.

### 9.2 Find maximum

Input:

```text
[10, 50, 20, 80, 30]
```

| Step | Current element | Previous max | New max |
|---:|---:|---:|---:|
| Initial | 10 | — | 10 |
| 1 | 50 | 10 | 50 |
| 2 | 20 | 50 | 50 |
| 3 | 80 | 50 | 80 |
| 4 | 30 | 80 | 80 |

Final maximum: `80`.

For all-negative input `{-10, -5, -20, -2}`, initialization gives `max = -10`; the final maximum is `-2`.

## 10. Time and Space Complexity

| Operation | Time complexity | Auxiliary space |
|---|---|---|
| Read `n` array elements | O(n) | O(n) for the input array |
| Calculate array sum | O(n) | O(1) |
| Find maximum | O(n) | O(1) |
| Linear search | O(n) worst case | O(1) |
| Binary search on sorted data | O(log n) | O(1) for iterative version |

**Time complexity** describes how the number of operations grows with input size.

**Auxiliary space complexity** describes extra memory used by the algorithm, excluding the input storage.

For both warm-up methods, each element is visited once, so time is O(n). The methods use a fixed number of additional variables, so auxiliary space is O(1).

## 11. Common Mistakes

1. **Starting to code before understanding the requirement.** First identify input, output and constraints.
2. **Ignoring constraints.** A solution that works for five elements may not work for 100,000.
3. **Using binary search on unsorted input.** Binary search depends on sorted order.
4. **Initializing maximum to zero.** This fails for arrays containing only negative values. Initialize from the first element when the array is non-empty.
5. **Using `int` for a potentially large sum.** Calculate the maximum possible result and use `long` when needed.
6. **Casting after an overflowing operation.** Cast an operand before addition or multiplication when necessary.
7. **Accessing `arr[0]` without validating the array.** An empty array has no index zero.
8. **Mixing input/output with algorithm logic.** A separate method makes the solution easier to test.
9. **Testing only one example.** Include boundaries, negative values, duplicates and numeric limits.
10. **Assuming successful compilation proves correctness.** Trace the algorithm and test it against the specification.

## 12. Edge Cases

For the maximum-element problem:

| Input | Expected behaviour |
|---|---|
| `{7}` | Return `7` |
| `{-10, -5, -20}` | Return `-5` |
| `{5, 5, 5}` | Return `5` |
| `{0, 10, 0}` | Return `10` |
| `{Integer.MIN_VALUE, Integer.MAX_VALUE}` | Return `Integer.MAX_VALUE` |
| `{}` | Reject or handle according to the method contract |
| `null` | Reject or handle according to the method contract |

For the sum problem:
- an array of zeros should return zero;
- negative and positive values should be added correctly;
- use `long` for the given maximum constraints;
- an empty array, if allowed by a method contract, has sum zero;
- null should be handled according to the method contract.

## 13. Problem-Solving Patterns

This session introduced the following ideas:

### 13.1 Linear traversal

Visit each element once. Use it for:
- summing elements;
- counting values;
- finding minimum or maximum;
- checking whether a condition holds for all elements.

### 13.2 Brute force first

Develop the direct approach, then look for unnecessary work. Do not assume a more complicated algorithm is automatically better.

### 13.3 Divide the search space

Binary search repeatedly halves a sorted search range. It is an early example of using a problem property—in this case sorted order—to avoid checking every element.

### 13.4 Separate algorithm from input/output

Keep the core solution in a method such as `calculateSum()` or `findMaximum()`. This makes it easier to test the algorithm independently.

## 14. Practice Problems

The DSA 1 timetable specifies:
- Set up a reusable Java solution template.
- Solve two warm-up problems.

Completed warm-ups:

| Problem | Difficulty | Status |
|---|---|---|
| Calculate the sum of array elements | Easy | Completed |
| Find the largest element in an array | Easy | Completed |

Additional revision exercises:

1. Find the minimum element in an array.
2. Count how many even numbers are in an array.
3. Search for a target using linear search and return its index, or `-1` if absent.
4. Check whether all elements in an array are positive.
5. Find the second-largest distinct element, and define how the method should behave if one does not exist.

Attempt these without looking at solutions first.

## 15. Interview Questions and Answers

### Q1. What is DSA?

**Answer:** DSA stands for Data Structures and Algorithms. Data structures organize data, while algorithms define procedures for processing it.

### Q2. Why are input constraints important?

**Answer:** Constraints describe valid input sizes and value ranges. They help determine whether an algorithm and its data types are suitable.

### Q3. What is brute force?

**Answer:** Brute force is a straightforward approach that systematically checks candidates or possibilities. It is often useful as a simple baseline.

### Q4. What is optimization?

**Answer:** Optimization improves resource usage, such as execution time or auxiliary memory, while preserving correctness.

### Q5. What is the difference between linear search and binary search?

**Answer:** Linear search checks elements sequentially and takes O(n) time in the worst case. Binary search repeatedly halves the search range and takes O(log n) time, but requires sorted data.

### Q6. What is a loop invariant?

**Answer:** A loop invariant is a condition that remains true at a defined point in every loop iteration. It can be used to reason about correctness.

### Q7. Why initialize the maximum with the first array element?

**Answer:** It ensures the initial maximum comes from the input. Initializing to zero can give an incorrect result when every element is negative.

### Q8. What is the difference between time and space complexity?

**Answer:** Time complexity describes how operation count grows with input size. Space complexity describes memory usage; auxiliary space specifically excludes the input storage.

### Q9. Why use `long` for the array sum in this session?

**Answer:** Under the given constraints, the sum can reach 10,000,000,000, which exceeds the maximum `int` value.

### Q10. Why separate the solution into a method?

**Answer:** It separates algorithm logic from input/output, improves reuse and makes the method easier to test.

### Q11. What is an edge case?

**Answer:** An edge case is an input at or near a boundary or an unusual condition, such as a single-element array, all-negative values, duplicates or empty input.

### Q12. Does code that compiles necessarily produce a correct algorithm?

**Answer:** No. Compilation checks syntax and type rules. Correctness requires the algorithm to satisfy the problem's specification for every valid input.

## 16. Revision Summary

Remember these points:

- DSA means Data Structures and Algorithms.
- Understand the problem before coding.
- Read constraints before choosing an algorithm or data type.
- Build a brute-force baseline before optimizing.
- Optimization must preserve correctness.
- Use initialization, maintenance and termination to reason about loop correctness.
- Keep algorithm logic in separate Java methods.
- `Scanner` is convenient for learning and ordinary input.
- `BufferedReader` can be useful for large input.
- Test normal cases and edge cases.
- Use `long` when a calculation can exceed the `int` range.
- A single traversal is O(n) time and O(1) auxiliary space.
- Binary search is O(log n) and requires sorted input.

## 17. Self-Assessment

Try answering these without looking at the explanations.

1. Explain the difference between a data structure and an algorithm.
2. Why should constraints be read before selecting an approach?
3. What is the worst-case time complexity of linear search?
4. What property does binary search require?
5. Explain initialization, maintenance and termination for the maximum-element algorithm.
6. Why is `long` needed for the array-sum constraints in this session?
7. What is the difference between input space and auxiliary space?
8. Name four edge cases for an array algorithm.
9. Why is a separate `findMaximum()` method useful?
10. Explain why initializing `max` to zero can fail.

**Completion check:** You should be able to explain the workflow, implement both warm-up problems without copying, analyse their complexity and describe how you would test them.

## 18. Further Learning

Before moving to DSA 2, make sure you can:

- read a problem statement and extract its input, output and constraints;
- write a straightforward solution before attempting optimization;
- explain why the solution is correct;
- create and run a Java class in your DSA practice project;
- read an integer array using `Scanner`;
- write and call a separate Java method;
- test negative, duplicate, single-element and boundary inputs;
- identify when integer overflow may occur;
- explain O(1), O(log n), O(n), O(n log n) and O(n²) at a basic level.

### Next session

**DSA 2 – Time complexity: Big O, Omega and Theta**

Planned subtopics from the timetable:
- asymptotic bounds;
- best, average and worst cases;
- constant, linear, quadratic, cubic, logarithmic, exponential and factorial growth.

Do not start DSA 2 until you are ready to proceed.

---

## Session Completion Record

- **Session:** DSA 1
- **Topic:** DSA roadmap, problem-solving workflow and Java setup
- **Warm-up 1:** Array sum – completed
- **Warm-up 2:** Find maximum element – completed
- **Learner confirmation:** DSA 1 completed
- **Next session:** DSA 2
