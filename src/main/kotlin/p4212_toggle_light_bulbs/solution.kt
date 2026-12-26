package p4212_toggle_light_bulbs

class Solution {
    fun toggleLightBulbs(bulbs: List<Int>): List<Int> {
        val arr = BooleanArray(101)
        val rez = mutableListOf<Int>()
        for (N in bulbs) arr[N] = !arr[N]
        for (i in 0 until 101)
            if (arr[i]) rez.add(i)
        return rez
    }
}
