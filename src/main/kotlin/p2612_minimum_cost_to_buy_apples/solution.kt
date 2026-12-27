package p2612_minimum_cost_to_buy_apples

class Solution {

    private data class Travel(
        val location: Int,
        val totalCost: Long
    )

    fun minCost(n: Int, roads: Array<IntArray>, appleCost: IntArray, k: Int): LongArray {
        val minCostArray = LongArray(n)
        val roadMap = constructRoadMap(roads)

        for (i in 1..n) {
            minCostArray[i - 1] = findMinCost(i, roadMap, appleCost, k)
        }

        return minCostArray
    }

    private fun constructRoadMap(roads: Array<IntArray>): HashMap<Int, MutableList<Pair<Int, Int>>> {
        val cityMap = HashMap<Int, MutableList<Pair<Int, Int>>>()

        roads.forEach { road ->
            cityMap.computeIfAbsent(road[0]) { mutableListOf() }.add(Pair(road[1], road[2]))
            cityMap.computeIfAbsent(road[1]) { mutableListOf() }.add(Pair(road[0], road[2]))
        }

        return cityMap
    }

    private fun findMinCost(
        startPoint: Int,
        roadMap: HashMap<Int, MutableList<Pair<Int, Int>>>,
        appleCost: IntArray,
        k: Int
    ): Long {
        val costQueue = PriorityQueue<Travel> { tr1, tr2 -> tr1.totalCost.minus(tr2.totalCost).toInt() }
        costQueue.add(Travel(startPoint, 0))

        val visited = BooleanArray(appleCost.size + 1)

        var minCost = Long.MAX_VALUE

        while (costQueue.isNotEmpty()) {
            val (currentLocation, currentTotalCost) = costQueue.poll()

            visited[currentLocation] = true

            minCost = minOf(minCost, currentTotalCost + (currentTotalCost * k) + appleCost[currentLocation - 1])

            roadMap[currentLocation]?.forEach { (nextCity, cost) ->
                if (visited[nextCity]) {
                    return@forEach
                }

                costQueue.add(Travel(nextCity, currentTotalCost + cost))
            }
        }

        return minCost
    }
}
