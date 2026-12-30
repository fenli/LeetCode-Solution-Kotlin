package p2163_kth_distinct_string_in_an_array

class Solution {
    fun kthDistinct(arr: Array<String>, k: Int): String {
        val counts = LinkedHashMap<String, Int>()
        for (s in arr) {
            counts[s] = (counts[s] ?: 0) + 1
        }
        val distincts = counts.filter { (k, v) -> v == 1 }.keys.toList()
        return if (k > distincts.size) "" else distincts[k - 1]
    }
}
