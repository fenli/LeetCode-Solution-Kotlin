package p4101_maximum_product_of_three_elements_after_one_replacement

class Solution {
    // Complexity:
    // Time O(N) and Space O(1) where N is the length of nums.
    fun maxProduct(nums: IntArray): Long {
        var sum = 0
        var max = 0
        for (i in nums.indices) {
            val a = abs(nums[i])
            sum = maxOf(sum, a + max)
            max = maxOf(max, a)
        }
        return 100_000L * (sum - max) * max
    }
}
