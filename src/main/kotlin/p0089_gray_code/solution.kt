package p0089_gray_code

class Solution {
    fun grayCode(n: Int): List<Int> {
        val size = 1 shl n // 2^n
        return List(size) { i -> i xor (i shr 1) }
    }
}
