package p4330_minimum_lights_to_illuminate_a_road

class Solution {
    fun minLights(lights: IntArray): Int {
        val len = lights.size
        val inter = IntArray(len)
        for (i in 0 until len) {
            val light = lights[i]
            if (light>0) {
                val min = Math.max(0,i-light)
                val max = Math.min(len-1,i+light)
                inter[min] =  Math.max(inter[min],max-min+1)
            }
        }
        // println("inter \t${inter.joinToString("\t")}")
        for (i in 1 until len) {
            if (inter[i]==0) {
                if (inter[i-1]>1) {
                    inter[i]=inter[i-1]-1
                }
            }
            else {
                inter[i]=Math.max(inter[i-1]-1,inter[i])
            }
        }
        // println("inter \t${inter.joinToString("\t")}")
        var rez = 0
        var cou = 0
        for (i in 0 until len) {
            if (inter[i]==0) {
                cou++
            }
            else {
                rez += ((cou+2)/3)
                cou = 0
            }
        }
        rez += ((cou+2)/3)
        return rez
    }
}
