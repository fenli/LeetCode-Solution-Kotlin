package p2093_check_if_string_is_a_prefix_of_array

class Solution {
    fun isPrefixString(s: String, words: Array<String>): Boolean {
        val n = s.length
        var i = 0
        for (word in words) {
            if (n - i < word.length) return false
            for (c in word)
                if (c != s[i++]) return false
            if (i == n) return true
        }
        return false
    }
}
