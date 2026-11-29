package p4487_find_the_mirror_exception


class Solution {
    fun findMirrorException(nums: IntArray): Int {
        val set = nums.toHashSet()

        for (num in set) {
            val reversed = reverse(num)

            if (reversed !in set) {
                return num
            }
        }

        return -1
    }

    private fun reverse(num: Int): Int {
        var value = num
        var reversed = 0

        while (value > 0) {
            reversed = reversed * 10 + value % 10
            value /= 10
        }

        return reversed
    }
}

