package p0531_lonely_pixel_i

class Solution {
    fun findLonelyPixel(picture: Array<CharArray>): Int {
        val R = picture.size
        val C = picture[0].size
        val rows = hashMapOf<Int, Int>()
        val cols = hashMapOf<Int, Int>()
        var result = 0
        
        for (i in 0 until R) {
            for (j in 0 until C) {
                if (picture[i][j] == 'B') {
                    rows.merge(i, 1) { a, b -> a + b }
                    cols.merge(j, 1) { a, b -> a + b }
                }
            }
        }
        
        for (i in 0 until R) {
            for (j in 0 until C) {
                if (picture[i][j] == 'B' && 
                        rows.getOrDefault(i, 0) <= 1 && cols.getOrDefault(j, 0) <= 1) {
                    result += 1
                }
            }
        }
        return result
    }
}
