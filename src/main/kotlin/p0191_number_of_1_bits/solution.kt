package p0191_number_of_1_bits

class Solution {
    fun hammingWeight(n: Int): Int {
        var num = n
        var count = 0

        while (num != 0) {
            count += num and 1
            num = num ushr 1
        }

        return count
    }
}
