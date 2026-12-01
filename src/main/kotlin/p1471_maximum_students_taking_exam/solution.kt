package p1471_maximum_students_taking_exam

class Solution {
    fun maxStudents(seats: Array<CharArray>): Int {
        val m = seats.size
        val n = seats[0].size
        val fullMask = 1 shl n

        val broken = IntArray(m)
        for (r in 0 until m) {
            var mask = 0
            for (c in 0 until n) {
                if (seats[r][c] == '#') {
                    mask = mask or (1 shl c)
                }
            }
            broken[r] = mask
        }

        val validRowMasks = IntArray(fullMask) { mask ->
            if ((mask and (mask shl 1)) == 0) 1 else 0
        }

        var dp = IntArray(fullMask) { -1 }
        dp[0] = 0

        for (r in 0 until m) {
            val nextDp = IntArray(fullMask) { -1 }
            for (mask in 0 until fullMask) {
                if (validRowMasks[mask] == 0 || (mask and broken[r]) != 0) continue
                val count = Integer.bitCount(mask)
                for (prevMask in 0 until fullMask) {
                    if (dp[prevMask] == -1) continue
                    if ((mask and (prevMask shl 1)) == 0 && (mask and (prevMask shr 1)) == 0) {
                        nextDp[mask] = maxOf(nextDp[mask], dp[prevMask] + count)
                    }
                }
            }
            dp = nextDp
        }

        return dp.maxOrNull() ?: 0
    }
}
