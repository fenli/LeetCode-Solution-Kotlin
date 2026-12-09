package p2393_match_substring_after_replacement

class Solution {
    fun matchReplacement(str: String, sub: String, mappings: Array<CharArray>): Boolean {
        val charMappings = HashMap<Char, MutableSet<Char>>()
        for (pair in mappings) {
            charMappings.computeIfAbsent(pair[0]) { HashSet() }.add(pair[1])
        }
        // println ("charMappings=$charMappings")

        val matchSets = Array<Set<Char>>(75,{HashSet()})
        for (i in 0 until 75) {
            val c = '0'+i
            val set = HashSet<Char>()
            set.add(c)
            charMappings[c]?.forEach { set.add(it) }
            matchSets[i] = set
        }
        // println ("matchSets=${matchSets.toList()}")
        fun matchAt(start: Int): Boolean {
            for (i in 0 until sub.length) {
                val ch = sub[i]
                val pos = ch - '0'
                if (!matchSets[pos].contains(str[start+i])) {
                    return false
                }
            }
            return true
        }

        for (i in 0..str.length - sub.length) {
            if (matchAt(i)) {
                return true
            }
        }

        return false
    }

}
