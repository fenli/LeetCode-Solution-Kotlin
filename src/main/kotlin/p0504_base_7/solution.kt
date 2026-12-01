package p0504_base_7

class Solution {
    fun convertToBase7(num: Int): String {
        if (num == 0) return "0"

        var n = num.toLong()
        val negative = n < 0

        if (negative) n = -n

        val result = StringBuilder()

        while (n > 0) {
            result.append(n % 7)
            n /= 7
        }

        if (negative) result.append('-')

        return result.reverse().toString()
    }
}
