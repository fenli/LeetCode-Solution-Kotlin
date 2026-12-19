package p4489_count_subarrays_with_exactly_two_equal_endpoints


class Solution {
    fun countSubarrays(nums: IntArray): Int {
        val lastSeen = HashMap<Int, Int>()
        var result = 0

        for (i in nums.indices) {
            val num = nums[i]

            if (lastSeen.containsKey(num)) {
                result++
            }

            lastSeen[num] = i
        }

        return result
    }
}

