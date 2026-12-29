package p3826_maximum_profit_from_valid_topological_order_in_dag

class Solution {
    fun maxProfit(n: Int, edges: Array<IntArray>, score: IntArray): Int {
        // No constraints: the smallest scores go first
        if (edges.isEmpty()) {
            val sorted = score.sortedArray()
            var total = 0
            for (i in 0 until n) total += sorted[i] * (i + 1)
            return total
        }

        val pre = IntArray(n)
        for ((u, v) in edges) {
            pre[v] = pre[v] or (1 shl u)
        }

        val full = (1 shl n) - 1
        val dp = IntArray(1 shl n) { -1 }
        dp[0] = 0

        for (mask in 0 until full) {
            val current = dp[mask]
            if (current == -1) continue // not reachable by a valid order

            val position = Integer.bitCount(mask) + 1
            var remaining = full xor mask

            while (remaining != 0) {
                val i = Integer.numberOfTrailingZeros(remaining)
                remaining = remaining and (remaining - 1) // clear lowest set bit

                if ((pre[i] and mask) == pre[i]) {
                    val next = mask or (1 shl i)
                    val candidate = current + score[i] * position
                    if (candidate > dp[next]) dp[next] = candidate
                }
            }
        }

        return dp[full]
    }
}
