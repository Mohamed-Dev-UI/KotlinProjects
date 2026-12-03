# Maximum Subsequence Sum Algorithms

## 1. Introduction

The Maximum Subsequence Sum Problem is a classic algorithmic problem in computer science. It aims to find the contiguous subsequence (subarray) within a given array of integers that produces the largest possible sum.

A subsequence in this problem must consist of consecutive elements from the original array.

Example:

Given the following array:

```
A = [-2, 11, -4, 13, -5, 2]
```

The maximum-sum subsequence is:

```
[11, -4, 13]
```

Its sum is:

```
11 + (-4) + 13 = 20
```

Therefore, the maximum subsequence sum is 20.

There are several algorithms for solving this problem. They differ in their approaches, execution times, and efficiency.

## 2. MaxSubSlow Algorithm

### Description

MaxSubSlow is the simplest and least efficient approach to solving the Maximum Subsequence Sum problem. It uses a brute-force technique to examine every possible contiguous subsequence and calculate its sum independently.

### How It Works

1. Initialize a variable `maxSum` to zero.
2. Use the first loop to select the starting index of a subsequence.
3. Use the second loop to select its ending index.
4. Use the third loop to calculate the sum of all elements between the selected indices.
5. Compare the calculated sum with `maxSum` and update it if the new sum is greater.
6. After examining all possible subsequences, return `maxSum`.

### Pseudocode

```
MaxSubSlow(A, n):

    maxSum = 0

    for i = 0 to n-1:
        for j = i to n-1:

            currentSum = 0

            for k = i to j:
                currentSum += A[k]

            maxSum = max(maxSum, currentSum)

    return maxSum
```

### Complexity Analysis

- Time Complexity: O(n³), because the algorithm uses three nested loops, each potentially iterating up to n times.
- Space Complexity: O(1), because it uses only a fixed number of additional variables.

## 3. MaxSubFast Algorithm

### Description

MaxSubFast improves upon MaxSubSlow by eliminating the need to recalculate the sum of each subsequence from scratch. Instead, it maintains a running sum while extending the subsequence.

### How It Works

1. Initialize `maxSum` to zero.
2. Use the first loop to select the starting index.
3. Initialize `currentSum` to zero for each starting index.
4. Use the second loop to extend the subsequence by one element at a time.
5. Add the newly included element to `currentSum`.
6. Compare `currentSum` with `maxSum` and update it when necessary.
7. Return `maxSum` after examining all possible subsequences.

### Pseudocode

```
MaxSubFast(A, n):

    maxSum = 0

    for i = 0 to n-1:

        currentSum = 0

        for j = i to n-1:

            currentSum += A[j]

            maxSum = max(maxSum, currentSum)

    return maxSum
```

### Complexity Analysis

- Time Complexity: O(n²), because the algorithm uses two nested loops instead of three.
- Space Complexity: O(1), because it only requires a fixed number of additional variables.

## 4. MaxSubFaster Algorithm

### Description

MaxSubFaster uses a divide-and-conquer strategy to solve the Maximum Subsequence Sum problem. Instead of checking every possible subsequence individually, it divides the array into smaller parts, solves each part recursively, and combines the results.

### How It Works

The algorithm divides the array into two halves and considers three possibilities:

1. The maximum subsequence is entirely in the left half.
2. The maximum subsequence is entirely in the right half.
3. The maximum subsequence crosses the middle point.

It recursively calculates the maximum subsequence sum in both halves. Then, it calculates the maximum sum of a subsequence crossing the middle by finding:

- The maximum suffix sum of the left half.
- The maximum prefix sum of the right half.

Finally, it returns the largest of these three values.

### Pseudocode

```
MaxSubFaster(A, left, right):

    if left == right:
        return max(0, A[left])

    mid = (left + right) / 2

    leftMax = MaxSubFaster(A, left, mid)
    rightMax = MaxSubFaster(A, mid+1, right)

    leftSum = 0
    maxLeftSum = 0

    for i = mid down to left:
        leftSum += A[i]
        maxLeftSum = max(maxLeftSum, leftSum)

    rightSum = 0
    maxRightSum = 0

    for i = mid+1 to right:
        rightSum += A[i]
        maxRightSum = max(maxRightSum, rightSum)

    crossMax = maxLeftSum + maxRightSum

    return max(leftMax, rightMax, crossMax)
```

### Complexity Analysis

- Time Complexity: O(n log n), because the array is divided into two halves recursively, while each recursive level performs linear work to calculate the crossing sum.
- Space Complexity: O(log n), because of the recursive call stack.

## 5. Kadane's Algorithm (Linear Algorithm)

### Description

Kadane's Algorithm is an efficient dynamic programming approach that solves the Maximum Subsequence Sum problem in linear time. It avoids examining every possible subsequence by maintaining the maximum sum ending at the current position.

### How It Works

1. Initialize `currentSum` and `maxSum` to zero.
2. Iterate through the array once.
3. At each element, decide whether to:
    - Extend the previous subsequence by adding the current element.
    - Start a new subsequence from the current element.
4. Update `maxSum` whenever `currentSum` becomes larger.
5. Return `maxSum` after processing all elements.

### Pseudocode

```
MaxSubLinear(A, n):

    maxSum = 0
    currentSum = 0

    for i = 0 to n-1:

        currentSum = max(0, currentSum + A[i])

        maxSum = max(maxSum, currentSum)

    return maxSum
```

### Complexity Analysis

- Time Complexity: O(n), because the algorithm traverses the array only once.
- Space Complexity: O(1), because it uses only two variables regardless of the array size.

## 6. Comparison Between All Algorithms

| Algorithm          | Approach             | Time Complexity | Space Complexity |
| ------------------ | -------------------- | --------------- | ---------------- |
| MaxSubSlow         | Brute Force          | O(n³)           | O(1)             |
| MaxSubFast         | Improved Brute Force | O(n²)           | O(1)             |
| MaxSubFaster       | Divide and Conquer   | O(n log n)      | O(log n)         |
| Kadane's Algorithm | Dynamic Programming  | O(n)            | O(1)             |

## 7. Conclusion

The Maximum Subsequence Sum problem demonstrates how different algorithmic techniques can solve the same problem with significantly different performance.

- MaxSubSlow: Examines every possible subsequence and recalculates its sum.
- MaxSubFast: Improves efficiency by maintaining a running sum.
- MaxSubFaster: Applies divide and conquer to reduce the number of operations.
- Kadane's Algorithm: Achieves optimal linear time by making a decision at each element based on the previous maximum sum.

As the input size increases, the performance difference between these algorithms becomes increasingly significant. Kadane's Algorithm is generally the most efficient choice because it solves the problem in O(n) time with constant additional space.

Note: The presented implementations initialize the maximum sum to zero, allowing an empty subsequence. If the problem requires a non-empty subsequence, the initialization and handling of all-negative arrays must be adjusted.