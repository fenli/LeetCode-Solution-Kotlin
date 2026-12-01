package p0677_map_sum_pairs

class MapSum() {

    private class TrieNode {
        val children = Array<TrieNode?>(26) { null }
        var sum = 0
    }

    private val root = TrieNode()
    private val map = HashMap<String, Int>()

    fun insert(key: String, `val`: Int) {
        val diff = `val` - (map[key] ?: 0)
        map[key] = `val`

        var curr = root
        curr.sum += diff
        for (ch in key) {
            val idx = ch - 'a'
            val next = curr.children[idx] ?: TrieNode().also { curr.children[idx] = it }
            next.sum += diff
            curr = next
        }
    }

    fun sum(prefix: String): Int {
        var curr = root
        for (ch in prefix) {
            val idx = ch - 'a'
            curr = curr.children[idx] ?: return 0
        }
        return curr.sum
    }

}

/**
 * Your MapSum object will be instantiated and called as such:
 * var obj = MapSum()
 * obj.insert(key,`val`)
 * var param_2 = obj.sum(prefix)
 */
