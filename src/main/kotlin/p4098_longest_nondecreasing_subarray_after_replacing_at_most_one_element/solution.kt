package p4098_longest_nondecreasing_subarray_after_replacing_at_most_one_element

class Solution {
    fun longestSubarray(nums: IntArray): Int {
        val n = nums.size
        var res = 0
        var prevLen = 0
        var s1 = 0
        while (s1 < n) {
            var s2 = s1 + 1
            while (s2 < n && nums[s2] >= nums[s2 - 1]) s2++
            res = Math.max(
                res,
                s2 - s1 +
                    if (prevLen > 1 && ((nums[s1 - 2] <= nums[s1]) || (s2 - s1 > 1 && nums[s1 - 1] <= nums[s1 + 1])))
                        prevLen else 1
            )
            prevLen = s2 - s1
            s1 = s2
        }
        return Math.min(res, n)
    }
}
