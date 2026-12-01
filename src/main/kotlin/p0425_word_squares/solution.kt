package p0425_word_squares

class Solution {
    fun wordSquares(words: Array<String>): List<List<String>> {
        val result = mutableListOf<List<String>>()
        if (words.isEmpty()) return result

        val len = words[0].length
        val prefixMap = HashMap<String, MutableList<String>>()

        for (word in words) {
            for (i in 0..len) {
                val prefix = word.substring(0, i)
                prefixMap.getOrPut(prefix) { mutableListOf() }.add(word)
            }
        }

        val current = ArrayList<String>(len)

        fun backtrack(step: Int) {
            if (step == len) {
                result.add(ArrayList(current))
                return
            }

            val prefixBuilder = StringBuilder(step)
            for (row in 0 until step) {
                prefixBuilder.append(current[row][step])
            }
            val prefix = prefixBuilder.toString()

            val candidates = prefixMap[prefix] ?: return
            for (candidate in candidates) {
                current.add(candidate)
                backtrack(step + 1)
                current.removeAt(current.size - 1)
            }
        }

        for (word in words) {
            current.add(word)
            backtrack(1)
            current.removeAt(current.size - 1)
        }

        return result
    }
}
