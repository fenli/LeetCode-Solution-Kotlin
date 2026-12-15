package p2103_find_all_groups_of_farmland

class Solution {
    fun findFarmland(land: Array<IntArray>): Array<IntArray> {
        val m = land.size
        val n = land[0].size
        var count = 0
        for (i in 0 until m)
            for (j in 0 until n)
                if (land[i][j] == 1 && (i == 0 || land[i - 1][j] == 0) && (j == 0 || land[i][j - 1] == 0)) count++
        val res = Array(count) { IntArray(4) }
        var resIdx = 0
        for (i in 0 until m)
            for (j in 0 until n)
                if (land[i][j] == 1 && (i == 0 || land[i - 1][j] == 0) && (j == 0 || land[i][j - 1] == 0)) {
                    res[resIdx][0] = i
                    res[resIdx][1] = j
                    var rI = i
                    var bJ = j
                    while (rI < m - 1 && land[rI + 1][bJ] == 1) rI++
                    while (bJ < n - 1 && land[rI][bJ + 1] == 1) bJ++
                    res[resIdx][2] = rI
                    res[resIdx++][3] = bJ
                }
        return res
    }
}
