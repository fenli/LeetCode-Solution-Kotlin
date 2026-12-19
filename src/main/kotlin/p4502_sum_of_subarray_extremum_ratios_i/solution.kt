package p4502_sum_of_subarray_extremum_ratios_i


class Solution {
    fun extremumRatioSum(nums: IntArray): Double {
        var result = 0.0

        for (i in nums.indices) {
            var min = nums[i]
            var max = nums[i]

            for (j in i until nums.size) {
                min = minOf(min, nums[j])
                max = maxOf(max, nums[j])

                result += max.toDouble() / min
            }
        }

        return result
    }
}

