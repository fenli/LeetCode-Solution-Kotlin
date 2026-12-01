package p0260_single_number_iii

class Solution {
    fun singleNumber(nums: IntArray): IntArray {
        var xorAll = 0
        for (num in nums) {
            xorAll = xorAll xor num
        }

        val diffBit = xorAll and -xorAll

        var a = 0
        var b = 0
        for (num in nums) {
            if ((num and diffBit) == 0) {
                a = a xor num
            } else {
                b = b xor num
            }
        }

        return intArrayOf(a, b)
    }
}
