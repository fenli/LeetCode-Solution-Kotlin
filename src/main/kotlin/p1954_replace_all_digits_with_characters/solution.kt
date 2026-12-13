package p1954_replace_all_digits_with_characters

class Solution {
    // Complexity:
    // Time O(N) and Space O(N) where N is the length of s.
    fun replaceDigits(s: String): String {
        val s = s.toCharArray()
        for (i in 1..<s.size step 2) {
            s[i] = s[i - 1] + (s[i] - '0')
        }
        return String(s)
    }
}
