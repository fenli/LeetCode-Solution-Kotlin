package p0421_maximum_xor_of_two_numbers_in_an_array

class Solution {
    fun findMaximumXOR(nums: IntArray): Int {
        class TrieNode {
            val children = arrayOfNulls<TrieNode>(2)
        }

        val root = TrieNode()

        for (num in nums) {
            var curr = root
            for (bit in 30 downTo 0) {
                val b = (num ushr bit) and 1
                curr = curr.children[b] ?: TrieNode().also { curr.children[b] = it }
            }
        }

        var maxXor = 0
        for (num in nums) {
            var curr = root
            var currentXor = 0
            for (bit in 30 downTo 0) {
                val b = (num ushr bit) and 1
                val toggled = b xor 1
                val next = curr.children[toggled]
                if (next != null) {
                    currentXor = currentXor or (1 shl bit)
                    curr = next
                } else {
                    curr = curr.children[b]!!
                }
            }
            maxXor = maxOf(maxXor, currentXor)
        }

        return maxXor
    }
}
