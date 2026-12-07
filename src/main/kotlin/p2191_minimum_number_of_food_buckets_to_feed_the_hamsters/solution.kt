package p2191_minimum_number_of_food_buckets_to_feed_the_hamsters

class Solution {
    lateinit var hamsters: CharArray

    fun inBounds(idx: Int) = if (idx >= 0 && idx < hamsters.size) hamsters[idx] else null

    fun minimumBuckets(h: String): Int {
        hamsters = h.toCharArray()
        var idx = 0
        var prev = ' '
        var foodPlaced = 0
        val hamstersFed = Array<Boolean>(hamsters.size) { false }

        while (idx < hamsters.size) {
            val c = hamsters[idx]

            if (c == 'H' && !hamstersFed[idx]) {
                // if there's a hamster on the right and this one isn't fed
                if (inBounds(idx + 1) == 'H' || idx == hamsters.size - 1) {
                    // it means that the hamster must be fed from the left, no matter what
                    if (prev == '.') {
                        if (inBounds(idx - 2) != null) hamstersFed[idx - 2] = true
                        hamstersFed[idx] = true
                        foodPlaced++
                    } else {
                        return -1
                    }
                } else if (prev == 'H' || idx == 0) {
                    // must be fed from the right
                    if (inBounds(idx + 1) == '.') {
                        if (inBounds(idx + 2) != null) hamstersFed[idx + 2] = true
                        hamstersFed[idx] = true
                        foodPlaced++
                    } else {
                        return -1
                    }
                } else {
                    // no hamster on the left or on the right
                    // place it on the right to handle gaps
                    if (inBounds(idx + 2) != null) hamstersFed[idx + 2] = true
                    hamstersFed[idx] = true
                    foodPlaced++
                }
            }
            
            prev = c
            idx++
        }

        return foodPlaced
    }
}
