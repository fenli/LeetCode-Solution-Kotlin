package p0648_replace_words

class Solution {
    fun replaceWords(dictionary: List<String>, sentence: String): String {
        class TrieNode {
            val children = Array<TrieNode?>(26) { null }
            var isEnd = false
        }

        val root = TrieNode()
        for (word in dictionary) {
            var curr = root
            for (ch in word) {
                val idx = ch - 'a'
                curr = curr.children[idx] ?: TrieNode().also { curr.children[idx] = it }
            }
            curr.isEnd = true
        }

        return sentence.split(" ").joinToString(" ") { word ->
            var curr: TrieNode? = root
            val prefix = StringBuilder()
            var replaced = false

            for (ch in word) {
                val next = curr?.children?.get(ch - 'a') ?: break
                prefix.append(ch)
                if (next.isEnd) {
                    replaced = true
                    break
                }
                curr = next
            }

            if (replaced) prefix.toString() else word
        }
    }
}
