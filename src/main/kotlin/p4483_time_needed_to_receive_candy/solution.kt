package p4483_time_needed_to_receive_candy

class Solution {
    fun candyDistribution(numAdults: Int, numChildren: Int): Int {
        var adults = numAdults.toLong()
        var children = numChildren.toLong() + 1 // Include Bob
        var time = 0L

        // Process bags where both queues can receive
        // their full allocation (4 adults, 8 children).
        while (adults >= 4 && children > 8) {
            val adultRounds = adults / 4
            val childRounds = (children - 8 + 7) / 8
            val rounds = minOf(adultRounds, childRounds)

            adults -= rounds * 4
            children -= rounds * 8
            time += rounds
        }

        // Calculate the next bag's allocation to children.
        val childCandies = minOf(children, 8 + maxOf(0L, 4 - adults))

        // Bob receives a candy in this bag.
        if (children <= childCandies) {
            return (time * 5).toInt()
        }

        // Adults are fewer than 4, so their remaining
        // share goes to the children's queue.
        children -= 12 - adults

        // All remaining candies go to the children's queue.
        val remainingRounds = (children + 11) / 12

        return ((time + remainingRounds) * 5).toInt()
    }
}

