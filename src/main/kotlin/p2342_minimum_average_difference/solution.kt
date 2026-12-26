package p2342_minimum_average_difference

class Solution {
    fun minimumAverageDifference(nums: IntArray): Int {

        val n = nums.size
        val sum = nums.sumOf { it.toLong() }

        var min = Long.MAX_VALUE
        var minIndex = 0

        var leftSum = 0L
        for (i in 0 until nums.size) {
            leftSum += nums[i]
            val start = leftSum / (i + 1)
            val end = if (i == n - 1) 0 else (sum - leftSum) / (n - i - 1)

            val diff = abs(start - end)

            if (diff < min) {
                minIndex = i
                min = diff
            }
        }

        return minIndex
    }
}
