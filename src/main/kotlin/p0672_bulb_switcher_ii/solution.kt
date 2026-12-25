package p0672_bulb_switcher_ii

class Solution {
    fun flipLights(n: Int, presses: Int): Int {
        if (presses == 0) return 1
        val states = mutableSetOf<String>()

        for (b1 in 0..1) {
            for (b2 in 0..1) {
                for (b3 in 0..1) {
                    for (b4 in 0..1) {
                        val sum = b1 + b2 + b3 + b4
                        
                        if (sum <= presses && (presses - sum) % 2 == 0) {
                            val len = minOf(n, 6)
                            val sb = StringBuilder()
                            
                            for (i in 1..len) {
                                var state = 1 
                                
                                if (b1 == 1) state = 1 - state 
                                if (b2 == 1 && i % 2 == 0) state = 1 - state
                                if (b3 == 1 && i % 2 == 1) state = 1 - state 
                                if (b4 == 1 && i % 3 == 1) state = 1 - state 
                                
                                sb.append(state)
                            }
                            states.add(sb.toString())
                        }
                    }
                }
            }
        }
        
        return states.size
    }
}
