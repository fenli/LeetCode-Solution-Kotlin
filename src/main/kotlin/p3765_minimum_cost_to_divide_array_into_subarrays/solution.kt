package p3765_minimum_cost_to_divide_array_into_subarrays

class Solution {
    // Complexity:
    // Time O(N^2) and Space O(N) where N is the length of nums and costs.
    fun minimumCost(
        nums: IntArray,
        cost: IntArray,
        k: Int,
    ): Long {
        val n = nums.size
        val suffixNumsSum = LongArray(n + 1)
        val suffixCostSum = LongArray(n + 1)
        for (i in n - 1 downTo 0) {
            suffixNumsSum[i] = nums[i] + suffixNumsSum[i + 1]
            suffixCostSum[i] = cost[i] + suffixCostSum[i + 1]
        }

        // dp[i]:= minimumCost(nums[i..], cost[i..], k)
        val dp = LongArray(n + 1)
        for (i in n - 1 downTo 0) {
            dp[i] = (suffixNumsSum[i] + k) * suffixCostSum[i] +
                (i + 1).rangeTo(n).minOf { dp[it] - suffixNumsSum[it] * suffixCostSum[i] }
        }
        return dp[0]
    }
}
