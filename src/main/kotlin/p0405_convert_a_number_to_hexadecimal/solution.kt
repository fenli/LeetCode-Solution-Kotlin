package p0405_convert_a_number_to_hexadecimal

class Solution {
    fun toHex(num: Int): String {
        if (num == 0) return "0"

        val hexChars = "0123456789abcdef"
        val result = StringBuilder()

        var n = num

        repeat(8) {
            val digit = n and 0xF
            result.append(hexChars[digit])
            n = n ushr 4

            if (n == 0) return result.reverse().toString()
        }

        return result.reverse().toString()
    }
}
