package p3871_minimum_deletions_for_at_most_k_distinct_characters

class Solution {
    // Complexity:
    // Time O(N+MLogM) and Space O(M) where N is the length of s and M is the number
    // of allowed characters in s.
    fun minDeletion(
        s: String,
        k: Int,
    ): Int {
        val freq = IntArray(26)
        for (c in s) {
            freq[c - 'a']++
        }

        freq.sortDescending()
        return if (k < freq.size / 2) {
            s.length - (0..<k).sumOf { freq[it] }
        } else {
            (k..<freq.size).sumOf { freq[it] }
        }
    }
}
