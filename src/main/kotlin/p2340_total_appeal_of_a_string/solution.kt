package p2340_total_appeal_of_a_string


class Solution {
    fun appealSum(s: String): Long {
        var cur: Long = 0
        val prev = LongArray(26)
        return s.mapIndexed { index, c ->
            cur += index + 1 - prev[c - 'a']
            prev[c - 'a'] = index.toLong() + 1
            cur
        }.sum()
    }
}
