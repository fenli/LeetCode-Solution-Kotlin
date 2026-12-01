package p0212_word_search_ii

class Solution {
    fun findWords(board: Array<CharArray>, words: Array<String>): List<String> {
        class TrieNode {
            val children = Array<TrieNode?>(26) { null }
            var word: String? = null
        }

        val root = TrieNode()
        for (w in words) {
            var curr = root
            for (ch in w) {
                val idx = ch - 'a'
                curr = curr.children[idx] ?: TrieNode().also { curr.children[idx] = it }
            }
            curr.word = w
        }

        val m = board.size
        val n = board[0].size
        val result = mutableListOf<String>()
        val dirs = intArrayOf(-1, 0, 1, 0, -1)

        fun dfs(r: Int, c: Int, node: TrieNode) {
            val ch = board[r][c]
            if (ch == '#') return
            val next = node.children[ch - 'a'] ?: return

            if (next.word != null) {
                result.add(next.word!!)
                next.word = null
            }

            board[r][c] = '#'
            for (d in 0 until 4) {
                val nr = r + dirs[d]
                val nc = c + dirs[d + 1]
                if (nr in 0 until m && nc in 0 until n && board[nr][nc] != '#') {
                    dfs(nr, nc, next)
                }
            }
            board[r][c] = ch
        }

        for (r in 0 until m) {
            for (c in 0 until n) {
                dfs(r, c, root)
            }
        }

        return result
    }
}
