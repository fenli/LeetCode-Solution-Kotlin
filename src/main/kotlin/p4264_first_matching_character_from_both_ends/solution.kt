package p4264_first_matching_character_from_both_ends

class Solution {
    fun firstMatchingIndex(s: String): Int {
        val n = s.length

        for (i in 0 until (n + 1) / 2) {
            if (s[i] == s[n - 1 - i]) {
                return i
            }
        }

        return -1
    }
}
