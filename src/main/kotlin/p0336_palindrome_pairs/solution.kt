package p0336_palindrome_pairs

class Solution {
    fun palindromePairs(words: Array<String>): List<List<Int>> {
        class TrieNode {
            val children = Array<TrieNode?>(26) { null }
            var wordIndex = -1
            val palindromeSuffixIndices = mutableListOf<Int>()
        }

        val root = TrieNode()

        fun isPalindrome(s: String, start: Int, end: Int): Boolean {
            var l = start
            var r = end
            while (l < r) {
                if (s[l] != s[r]) return false
                l++
                r--
            }
            return true
        }

        for (i in words.indices) {
            val w = words[i]
            var curr = root
            for (j in w.length - 1 downTo 0) {
                if (isPalindrome(w, 0, j)) {
                    curr.palindromeSuffixIndices.add(i)
                }
                val idx = w[j] - 'a'
                curr = curr.children[idx] ?: TrieNode().also { curr.children[idx] = it }
            }
            curr.wordIndex = i
            curr.palindromeSuffixIndices.add(i)
        }

        val result = mutableListOf<List<Int>>()

        for (i in words.indices) {
            val w = words[i]
            var curr: TrieNode? = root
            var matchedAllChars = true

            for (j in w.indices) {
                if (curr!!.wordIndex != -1 && curr.wordIndex != i && isPalindrome(w, j, w.length - 1)) {
                    result.add(listOf(i, curr.wordIndex))
                }
                curr = curr.children[w[j] - 'a']
                if (curr == null) {
                    matchedAllChars = false
                    break
                }
            }

            if (matchedAllChars && curr != null) {
                for (j in curr.palindromeSuffixIndices) {
                    if (j != i) {
                        result.add(listOf(i, j))
                    }
                }
            }
        }

        return result
    }
}
