package p0211_design_add_and_search_words_data_structure

class WordDictionary() {
    private class TrieNode {
        val children = Array<TrieNode?>(26) { null }
        var isEnd = false
    }

    private val root = TrieNode()

    fun addWord(word: String) {
        var curr = root
        for (ch in word) {
            val idx = ch - 'a'
            curr = curr.children[idx] ?: TrieNode().also { curr.children[idx] = it }
        }
        curr.isEnd = true
    }

    fun search(word: String): Boolean {
        return dfs(word, 0, root)
    }

    private fun dfs(word: String, index: Int, node: TrieNode?): Boolean {
        if (node == null) return false
        if (index == word.length) return node.isEnd

        val ch = word[index]
        return if (ch == '.') {
            node.children.any { child -> dfs(word, index + 1, child) }
        } else {
            dfs(word, index + 1, node.children[ch - 'a'])
        }
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * var obj = WordDictionary()
 * obj.addWord(word)
 * var param_2 = obj.search(word)
 */
