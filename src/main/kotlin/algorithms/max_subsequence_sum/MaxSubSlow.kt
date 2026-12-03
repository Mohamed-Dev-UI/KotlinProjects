package algorithms.max_subsequence_sum

import java.lang.Integer.max

fun main() {

}

/**
 * ### Description
 *
 * MaxSubSlow is the simplest and least efficient approach to solving the Maximum Subsequence Sum problem. It uses a brute-force technique to examine every possible contiguous subsequence and calculate its sum independently.
 *
 * ### How It Works
 *
 * 1. Initialize a variable `maxSum` to zero.
 * 2. Use the first loop to select the starting index of a subsequence.
 * 3. Use the second loop to select its ending index.
 * 4. Use the third loop to calculate the sum of all elements between the selected indices.
 * 5. Compare the calculated sum with `maxSum` and update it if the new sum is greater.
 * 6. After examining all possible subsequences, return `maxSum`.
* */
fun maxSubSlow(
    arr: Array<Int>,
    n: Int
): Int {
    var maxSum = 0

    for (i in 0 until n) {
        for (j in i until n) {
            var currentSum = 0

            for (k in i..j) {
                currentSum += arr[k]
            }

            maxSum = max(maxSum, currentSum)
        }
    }

    return maxSum
}