package p0642_design_search_autocomplete_system

class AutocompleteSystem(sentences: Array<String>, times: IntArray) {
    private class TrieNode {
        val children = HashMap<Char, TrieNode>()
        val counts = HashMap<String, Int>()
    }

    private val root = TrieNode()
    private var curr: TrieNode? = root
    private val currentInput = StringBuilder()

    init {
        for (i in sentences.indices) {
            addSentence(sentences[i], times[i])
        }
    }

    private fun addSentence(sentence: String, count: Int) {
        var node = root
        for (ch in sentence) {
            node = node.children.getOrPut(ch) { TrieNode() }
            node.counts[sentence] = (node.counts[sentence] ?: 0) + count
        }
    }

    fun input(c: Char): List<String> {
        if (c == '#') {
            if (currentInput.isNotEmpty()) {
                val finished = currentInput.toString()
                addSentence(finished, 1)
                currentInput.clear()
            }
            curr = root
            return emptyList()
        }

        currentInput.append(c)
        curr = curr?.children?.get(c)
        val node = curr ?: return emptyList()

        return node.counts.entries
            .sortedWith { a, b ->
                if (a.value != b.value) b.value.compareTo(a.value)
                else a.key.compareTo(b.key)
            }
            .take(3)
            .map { it.key }
    }
}

/**
 * Your AutocompleteSystem object will be instantiated and called as such:
 * var obj = AutocompleteSystem(sentences, times)
 * var param_1 = obj.input(c)
 */
